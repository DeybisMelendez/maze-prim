package com.deybismelendez.mazeprim;

/**
 * Clase que representa una entrada de la tabla de puntuación.
 *
 * Cada objeto almacena:
 * - el nombre del jugador
 * - el puntaje obtenido
 *
 * Esta clase es utilizada por la estructura BubbleSortScore
 * para ordenar los puntajes usando el algoritmo de ordenamiento
 * burbuja.
 */
public class ScoreEntry {

    // Nombre del jugador que obtuvo esta puntuación
    public String playerName;

    // Puntaje acumulado en la partida
    public int score;

    /**
     * Constructor principal para crear una entrada en el ranking.
     */
    public ScoreEntry(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
    }
}
