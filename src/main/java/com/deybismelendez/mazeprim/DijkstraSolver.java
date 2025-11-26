package com.deybismelendez.mazeprim;

/**
 * Clase encargada de resolver el laberinto utilizando el
 * algoritmo de Dijkstra para encontrar el camino más corto.
 *
 * Este algoritmo asigna pesos uniformes y utiliza una cola de prioridad
 * para expandir siempre la celda no visitada con menor distancia acumulada.
 *
 * Resultado final:
 * - lista ordenada que representa el camino óptimo desde (0,0) hasta (fin)
 */

import java.util.*;

public class DijkstraSolver {

    // Referencia al laberinto generado con Prim
    private MazePrim.Cell[][] grid;

    private int rows, cols;

    public DijkstraSolver(MazePrim.Cell[][] grid, int rows, int cols) {
        this.grid = grid;
        this.rows = rows;
        this.cols = cols;
    }

    /**
     * Nodo de apoyo usado en la cola de prioridad.
     * Comparable por distancia acumulada.
     */
    private static class Node implements Comparable<Node> {
        int r, c;
        int dist;

        Node(int r, int c, int dist) {
            this.r = r;
            this.c = c;
            this.dist = dist;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.dist, other.dist);
        }
    }

    /**
     * Ejecuta DIJKSTRA desde (0,0) hasta (rows-1,cols-1)
     * y retorna el camino óptimo como lista de coordenadas.
     */
    public List<int[]> findShortestPath() {

        // Matriz de costos mínimos (distancias)
        int[][] dist = new int[rows][cols];

        // Previos para reconstruir camino óptimo
        int[][] prevR = new int[rows][cols];
        int[][] prevC = new int[rows][cols];

        // Inicializar distancias a infinito
        for (int[] d : dist)
            Arrays.fill(d, Integer.MAX_VALUE);

        /**
         * Cola de prioridad (min-heap):
         * siempre entrega el nodo no visitado con menor distancia acumulada.
         */
        PriorityQueue<Node> pq = new PriorityQueue<>();

        // El inicio (0,0) tiene costo 0
        dist[0][0] = 0;
        pq.add(new Node(0, 0, 0));

        // Matriz para marcar visitados
        boolean[][] visited = new boolean[rows][cols];

        /**
         * PROCESO PRINCIPAL DE DIJKSTRA
         */
        while (!pq.isEmpty()) {

            Node current = pq.poll();

            // Si ya fue atendido, ignorar
            if (visited[current.r][current.c])
                continue;

            visited[current.r][current.c] = true;

            // Si llega al destino, se puede terminar
            if (current.r == rows - 1 && current.c == cols - 1)
                break;

            MazePrim.Cell cell = grid[current.r][current.c];

            /**
             * EXPANSIÓN DE VECINOS ACCESIBLES
             * (solo donde NO hay paredes)
             */

            // Arriba
            if (!cell.top && current.r > 0)
                relax(current.r, current.c, current.r - 1, current.c, dist, prevR, prevC, pq);

            // Derecha
            if (!cell.right && current.c < cols - 1)
                relax(current.r, current.c, current.r, current.c + 1, dist, prevR, prevC, pq);

            // Abajo
            if (!cell.bottom && current.r < rows - 1)
                relax(current.r, current.c, current.r + 1, current.c, dist, prevR, prevC, pq);

            // Izquierda
            if (!cell.left && current.c > 0)
                relax(current.r, current.c, current.r, current.c - 1, dist, prevR, prevC, pq);
        }

        /**
         * RECONSTRUCCIÓN DEL CAMINO ÓPTIMO
         *
         * desde el final (destino) hasta el origen usando prevR / prevC.
         */
        List<int[]> path = new ArrayList<>();

        int r = rows - 1, c = cols - 1;

        while (!(r == 0 && c == 0)) {
            path.add(new int[]{r, c});
            int prevRow = prevR[r][c];
            int prevCol = prevC[r][c];
            r = prevRow;
            c = prevCol;
        }

        // Agregar origen
        path.add(new int[]{0, 0});
        Collections.reverse(path);

        return path;
    }

    /**
     * Relajación básica de arista:
     * Si encontramos un camino más corto hacia el nodo destino,
     * actualizamos distancia y predecesor.
     */
    private void relax(int r1, int c1, int r2, int c2,
                       int[][] dist,
                       int[][] prevR, int[][] prevC,
                       PriorityQueue<Node> pq) {

        // Todas las aristas cuestan 1
        int newDist = dist[r1][c1] + 1;

        if (newDist < dist[r2][c2]) {

            // Actualizar distancia
            dist[r2][c2] = newDist;

            // Guardar referencia para reconstrucción
            prevR[r2][c2] = r1;
            prevC[r2][c2] = c1;

            // Insertar nodo actualizado en la cola
            pq.add(new Node(r2, c2, newDist));
        }
    }
}
