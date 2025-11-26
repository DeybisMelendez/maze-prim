package com.deybismelendez.mazeprim;

/**
 * Clase encargada de generar un laberinto utilizando
 * el algoritmo de Prim adaptado para laberintos.
 *
 * Este algoritmo crea un laberinto perfecto:
 * - sin ciclos
 * - sin áreas aisladas
 * - un único camino entre dos puntos
 */

import java.util.*;

public class MazePrim {

    /**
     * Clase interna Cell.
     * Representa una celda dentro del laberinto.
     *
     * Cada pared (top, right, bottom, left)
     * indica si existe o no.
     *
     * visited indica si ya pertenece al laberinto generado.
     */
    public static class Cell {
        public boolean visited = false;
        public boolean top = true;
        public boolean right = true;
        public boolean bottom = true;
        public boolean left = true;
    }

    /**
     * Método principal que genera un laberinto con Prim.
     */
    public Cell[][] generate(int rows, int cols) {

        // Matriz de celdas del laberinto
        Cell[][] maze = new Cell[rows][cols];

        // Inicializar todas las celdas con sus paredes intactas
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                maze[r][c] = new Cell();
            }
        }

        Random random = new Random();

        // Seleccionar una celda inicial al azar
        int startRow = random.nextInt(rows);
        int startCol = random.nextInt(cols);

        maze[startRow][startCol].visited = true;

        /**
         * Lista de paredes frontera.
         * Cada elemento es un array de 4 enteros:
         * [row_a, col_a, row_b, col_b]
         *
         * Representa una pared entre celda A y celda vecina B.
         *
         * Estructura usada como lista dinámica (ArrayList):
         * - permite insertar
         * - permite eliminar aleatoriamente
         */
        List<int[]> wallList = new ArrayList<>();

        // Agregar paredes de la primera celda
        addNeighborWalls(startRow, startCol, wallList, rows, cols);

        /**
         * Proceso central de Prim:
         * mientras existan paredes frontera
         * tomar una al azar
         * si conecta con celda no visitada → derribar pared
         */
        while (!wallList.isEmpty()) {

            int randomIndex = random.nextInt(wallList.size());

            // extrae pared aleatoria
            int[] wall = wallList.remove(randomIndex);

            int r = wall[0];
            int c = wall[1];
            int nr = wall[2];
            int nc = wall[3];

            // Si la celda vecina NO está en el árbol del laberinto
            if (!maze[nr][nc].visited) {

                // Derribar pared entre ambas celdas
                removeWall(maze, r, c, nr, nc);

                // Marcar como parte del laberinto
                maze[nr][nc].visited = true;

                // Agregar paredes frontera futuras
                addNeighborWalls(nr, nc, wallList, rows, cols);
            }
        }

        return maze;
    }

    /**
     * Agrega a la lista las paredes frontera alrededor de una celda.
     */
    private void addNeighborWalls(int r, int c, List<int[]> wallList, int rows, int cols) {

        // Cada pared se define como un vínculo entre A → B

        if (r > 0)         wallList.add(new int[]{r, c, r - 1, c});
        if (c < cols - 1)  wallList.add(new int[]{r, c, r, c + 1});
        if (r < rows - 1)  wallList.add(new int[]{r, c, r + 1, c});
        if (c > 0)         wallList.add(new int[]{r, c, r, c - 1});
    }

    /**
     * Elimina la pared entre dos celdas vecinas.
     * Recibe 2 posiciones:
     * (r1,c1) celda A
     * (r2,c2) celda B
     *
     * Y elimina la pared en ambos sentidos.
     */
    private void removeWall(Cell[][] maze, int r1, int c1, int r2, int c2) {

        // Mismo r (movimiento horizontal)
        if (r1 == r2) {

            if (c1 < c2) {
                maze[r1][c1].right = false;
                maze[r2][c2].left = false;
            } else {
                maze[r1][c1].left = false;
                maze[r2][c2].right = false;
            }

        } else { // movimiento vertical

            if (r1 < r2) {
                maze[r1][c1].bottom = false;
                maze[r2][c2].top = false;
            } else {
                maze[r1][c1].top = false;
                maze[r2][c2].bottom = false;
            }
        }
    }

}
