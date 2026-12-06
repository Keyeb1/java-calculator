package org.example;

import java.util.ArrayList;
import java.util.List;

/** Verwaltet den Zustand einer eigenständigen Taschenrechnersitzung. */
public final class CalculatorSession {
  private final ExpressionEvaluator evaluator = new ExpressionEvaluator();
  private final List<HistoryEntry> history = new ArrayList<>();
  private MathValue lastResult;
  private AngleMode angleMode = AngleMode.DEG;

  /**
   * Wertet den Ausdruck mit dem aktuellen Winkelmodus und dem letzten Ergebnis aus.
   * Nur erfolgreiche Auswertungen aktualisieren das Ergebnis und den Verlauf.
   */
  public double evaluate(String expression) {
    return evaluateValue(expression).asScalar();
  }

  public MathValue evaluateValue(String expression) {
    MathValue result = evaluator.evaluateValue(expression, angleMode, lastResult);
    history.add(new HistoryEntry(expression, result, angleMode, lastResult));
    lastResult = result;
    return result;
  }

  /** Gibt das aktuelle Ergebnis zurück, oder null, wenn kein Ergebnis verfügbar ist. */
  public Double getLastResult() {
    return lastResult == null ? null : lastResult.asScalar();
  }

  public MathValue getLastValue() {
    return lastResult;
  }

  public AngleMode getAngleMode() {
    return angleMode;
  }

  /** Gibt eine unveränderliche Momentaufnahme in Berechnungsreihenfolge zurück. */
  public List<HistoryEntry> getHistory() {
    return List.copyOf(history);
  }

  /** Setzt das Ergebnis für ans zurück. */
  public void resetLastResult() {
    lastResult = null;
  }

  public AngleMode toggleAngleMode() {
    angleMode = angleMode == AngleMode.DEG ? AngleMode.RAD : AngleMode.DEG;
    return angleMode;
  }
}
