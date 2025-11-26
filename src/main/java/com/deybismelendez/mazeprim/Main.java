package com.deybismelendez.mazeprim;

/**
 * Punto de entrada principal del proyecto.
 * Este archivo arranca el videojuego del laberinto.
 *
 * Proyecto académico donde se implementan:
 * - Algoritmo de Prim para generar laberinto aleatorio
 * - Algoritmo de Dijkstra para encontrar la ruta más corta
 * - Burbuja (Bubble Sort) para ordenar tabla de puntuación
 * - Uso de estructuras de datos y GUI con Swing
 */

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Se crea la ventana principal del juego
        JFrame mainWindow = new JFrame("Laberinto generado con PRIM");

        // Cuando se cierre la ventana, termina el programa
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Se añade el panel donde ocurre todo el juego
        mainWindow.add(new MazeGame());

        // Ajusta el tamaño automáticamente al contenido
        mainWindow.pack();

        // Centra la ventana en la pantalla
        mainWindow.setLocationRelativeTo(null);

        // Finalmente muestra la ventana
        mainWindow.setVisible(true);
    }
}
