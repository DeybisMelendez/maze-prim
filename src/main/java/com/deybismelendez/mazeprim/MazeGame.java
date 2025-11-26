package com.deybismelendez.mazeprim;

/**
 * Clase gráfica principal del juego.
 * Esta clase administra:
 * - El laberinto generado con el algoritmo de Prim
 * - El cálculo del camino óptimo mediante Dijkstra
 * - El movimiento del jugador
 * - La puntuación
 * - El HUD de información
 * - La tabla de puntuación con ordenamiento burbuja
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MazeGame extends JPanel {

    // Tamaño del laberinto en celdas
    private final int rows = 30;
    private final int cols = 30;
    private final int cellSize = 20;

    // Estructura que contiene el laberinto generado con PRIM
    private MazePrim.Cell[][] mazeGrid;

    // Caminos devuelto por Dijkstra
    private java.util.List<int[]> shortestPath;

    // Estructura de tabla de puntuación usando burbuja (requerimiento académico)
    private BubbleSortScore scoreBoard = new BubbleSortScore();

    // Posición del jugador
    private int playerRow = 0, playerCol = 0;

    // Indice del camino óptimo
    private int pathIndex = 0;

    // Mostrar solución sólo al final
    private boolean showSolution = false;

    // Puntaje actual
    private int score = 0;

    // Contador de pasos del jugador
    private int steps = 0;

    // Constructor principal del panel
    public MazeGame() {
        setPreferredSize(new Dimension(cols * cellSize, rows * cellSize + 50));

        // Generación inicial de laberinto
        startNewMaze();

        // Necesario para que se detecten teclas
        setFocusable(true);
        requestFocusInWindow();

        // Listener de teclado para mover al jugador
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleMovement(e.getKeyCode());
            }
        });
    }

    /**
     * Inicializa un nuevo laberinto usando Prim
     * y vuelve a calcular ruta con Dijkstra
     */
    private void startNewMaze() {

        // Generar laberinto por algoritmo de PRIM
        MazePrim generator = new MazePrim();
        mazeGrid = generator.generate(rows, cols);

        // Resolver camino óptimo con DIJKSTRA
        DijkstraSolver solver = new DijkstraSolver(mazeGrid, rows, cols);
        shortestPath = solver.findShortestPath();

        // Reiniciar estado del jugador
        playerRow = 0;
        playerCol = 0;
        steps = 0;
        score = 0;
        pathIndex = 0;
        showSolution = false;

        repaint();
    }

    /**
     * Maneja el movimiento del jugador en base a teclas
     * Valida si el movimiento es correcto comparando contra el camino óptimo
     */
    private void handleMovement(int key) {

        int nextRow = playerRow;
        int nextCol = playerCol;

        MazePrim.Cell cell = mazeGrid[playerRow][playerCol];

        // Movimiento según tecla presionada
        switch (key) {
            case KeyEvent.VK_UP -> { if (!cell.top) nextRow--; }
            case KeyEvent.VK_RIGHT -> { if (!cell.right) nextCol++; }
            case KeyEvent.VK_DOWN -> { if (!cell.bottom) nextRow++; }
            case KeyEvent.VK_LEFT -> { if (!cell.left) nextCol--; }
        }

        // Si no se mueve, ignorar
        if (nextRow == playerRow && nextCol == playerCol) return;

        playerRow = nextRow;
        playerCol = nextCol;
        steps++;

        // Validación de aciertos / errores
        if (pathIndex + 1 < shortestPath.size()) {

            int[] nextCorrect = shortestPath.get(pathIndex + 1);

            // Si avanzó correctamente en el camino óptimo
            if (nextRow == nextCorrect[0] && nextCol == nextCorrect[1]) {

                pathIndex++;

                // Si llega al final del camino predeterminado
                if (pathIndex == shortestPath.size() - 1) {
                    score = 10 + steps;
                    showSolutionAndRestart("¡Correcto! +10 puntos\nPuntuación total: " + score);
                    return;
                }

            } else {
                // Si se desvía del camino óptimo
                score = steps;
                showSolutionAndRestart("Te desviaste.\nPuntuación total: " + score);
                return;
            }
        }
        repaint();
    }

    /**
     * Muestra solución, reinicia, y guarda puntuación
     */
    private void showSolutionAndRestart(String message) {

        showSolution = true;
        repaint();

        JOptionPane.showMessageDialog(this, message);

        String playerName = JOptionPane.showInputDialog("Ingresa tu nombre:");
        if (playerName == null || playerName.isBlank()) playerName = "Jugador";

        // Agregar puntaje a ScoreBoard (ordenado por burbuja)
        scoreBoard.add(playerName, score);

        showSolution = false;
        startNewMaze();
    }

    /**
     * Render gráfico del laberinto, jugador, HUD y puntuaciones
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;


        // === DIBUJAR LABERINTO === (generado con PRIM)

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(4));

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int x = c * cellSize;
                int y = r * cellSize;

                MazePrim.Cell cell = mazeGrid[r][c];

                if (cell.top)    g2.drawLine(x, y, x + cellSize, y);
                if (cell.right)  g2.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
                if (cell.bottom) g2.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
                if (cell.left)   g2.drawLine(x, y, x, y + cellSize);
            }
        }


        // === DIBUJAR SOLUCIÓN (DIJKSTRA) SI ES NECESARIO ===

        if (showSolution) {

            g2.setColor(Color.RED);
            g2.setStroke(new BasicStroke(4));

            for (int i = 0; i < shortestPath.size() - 1; i++) {

                int[] a = shortestPath.get(i);
                int[] b = shortestPath.get(i + 1);

                int ax = a[1] * cellSize + cellSize / 2;
                int ay = a[0] * cellSize + cellSize / 2;
                int bx = b[1] * cellSize + cellSize / 2;
                int by = b[0] * cellSize + cellSize / 2;

                g2.drawLine(ax, ay, bx, by);
            }
        }


        // === DIBUJAR JUGADOR ===

        int px = playerCol * cellSize;
        int py = playerRow * cellSize;

        g2.setColor(Color.BLUE);
        g2.fillOval(px + cellSize / 4, py + cellSize / 4, cellSize / 2, cellSize / 2);


        // === DIBUJAR SALIDA (META) ===

        int[] exit = shortestPath.get(shortestPath.size() - 1);

        int ex = exit[1] * cellSize;
        int ey = exit[0] * cellSize;

        g2.setColor(Color.GREEN);
        g2.fillOval(ex + cellSize / 4, ey + cellSize / 4, cellSize / 2, cellSize / 2);


        // === PANEL HUD ===

        int hudX = 0;
        int hudY = rows * cellSize;
        int hudW = cols * cellSize;
        int hudH = 50;

        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(hudX, hudY, hudW, hudH);

        // Mostrar pasos
        g2.setColor(Color.YELLOW);
        g2.drawString("Pasos: " + steps, 20, hudY + 20);

        // Mostrar tabla TOP 3
        g2.setColor(Color.CYAN);
        g2.drawString("TOP 3", 100, hudY + 20);

        g2.setFont(new Font("Consolas", Font.PLAIN, 13));

        int tx = 160;
        int ty = hudY + 20;

        int rank = 1;
        for (ScoreEntry entry : scoreBoard.top()) {
            g2.drawString(rank + ") " + entry.playerName + " - " + entry.score, tx, ty);
            ty += 14;
            rank++;
        }

        // Instrucciones
        g2.setColor(Color.WHITE);
        g2.drawString("Usa las flechas para moverte,", 380, hudY + 15);
        g2.drawString("Llega al punto verde siguiendo", 380, hudY + 30);
        g2.drawString("el camino más corto.", 380, hudY + 45);
    }
}
