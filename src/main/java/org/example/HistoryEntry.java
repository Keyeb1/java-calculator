package org.example;

/**
 * Daten einer erfolgreichen Berechnung einschließlich des damaligen Auswertungskontexts.
 * previousValue ist null, wenn für die Berechnung kein ans verfügbar war.
 */
public record HistoryEntry(String expression, MathValue value, AngleMode angleMode, MathValue previousValue) {
  public HistoryEntry(String expression, double result, AngleMode angleMode, Double previousResult) {
    this(expression, new Scalar(result), angleMode,
        previousResult == null ? null : new Scalar(previousResult));
  }

  public double result() {
    return value.asScalar();
  }

  public Double previousResult() {
    return previousValue == null ? null : previousValue.asScalar();
  }
}
