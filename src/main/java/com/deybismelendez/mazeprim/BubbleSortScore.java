package com.deybismelendez.mazeprim;

/**
 * Clase encargada de almacenar y ordenar la tabla de puntuación
 * utilizando específicamente el algoritmo Burbuja (Bubble Sort),
 * por requerimiento académico.
 *
 * Características:
 * - Guarda el puntaje y nombre de cada jugador
 * - Ordena los puntajes de mayor a menor
 * - Mantiene solamente los mejores 3 resultados
 *
 * Bubble sort es un algoritmo O(n^2) que compara elementos adyacentes
 * e intercambia posiciones hasta dejar los mayores primero.
 */

import java.util.ArrayList;
import java.util.List;

public class BubbleSortScore {

    // Lista dinámica que almacena todas las puntuaciones registradas
    private List<ScoreEntry> scores = new ArrayList<>();


    /**
     * Inserta nuevo puntaje en la lista principal,
     * luego ejecuta ordenamiento burbuja
     * y finalmente limita la cantidad a 3 jugadores.
     */
    public void add(String name, int score) {
        scores.add(new ScoreEntry(name, score));
        bubbleSort();
        trimToTop3();
    }


    /**
     * Retorna la lista de mejores puntajes.
     */
    public List<ScoreEntry> top() {
        return scores;
    }


    /**
     * BUBBLE SORT (ordenamiento burbuja clásico)
     *
     * Recorre la lista múltiples veces comparando pares consecutivos.
     * Si encuentra elementos desordenados (menor antes que mayor),
     * intercambia sus posiciones.
     *
     * Se repite hasta que los valores más grandes
     * “flotan” hacia el inicio de la lista.
     */
    private void bubbleSort() {
        for (int i = 0; i < scores.size() - 1; i++) {
            for (int j = 0; j < scores.size() - i - 1; j++) {

                // Comparar elementos vecinos
                if (scores.get(j).score < scores.get(j + 1).score) {

                    // Intercambio
                    ScoreEntry tmp = scores.get(j);
                    scores.set(j, scores.get(j + 1));
                    scores.set(j + 1, tmp);
                }
            }
        }
    }


    /**
     * Mantiene solamente los mejores 3 puntajes.
     * (Elimina los elementos sobrantes al final de la lista)
     */
    private void trimToTop3() {
        while (scores.size() > 3)
            scores.remove(scores.size() - 1);
    }
}
