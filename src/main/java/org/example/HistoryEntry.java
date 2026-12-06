package org.example;

/**
 * Daten einer erfolgreichen Berechnung einschließlich des damaligen Auswertungskontexts.
 * previousResult ist null, wenn für die Berechnung kein ans verfügbar war.
 */
public record HistoryEntry(String expression, double result, AngleMode angleMode, Double previousResult) {
}
