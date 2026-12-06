package org.example;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorSessionTest {
  private static final double TOLERANCE = 1e-12;
  private final CalculatorSession session = new CalculatorSession();

  @Test
  void startsInDegreesWithNoResultOrHistory() {
    assertEquals(AngleMode.DEG, session.getAngleMode());
    assertNull(session.getLastResult());
    assertTrue(session.getHistory().isEmpty());

    assertThrows(IllegalArgumentException.class, () -> session.evaluate("ans"));

    assertNull(session.getLastResult());
    assertTrue(session.getHistory().isEmpty());
  }

  @Test
  void updatesAnsAndRecordsTheOriginalExpressionsAndPreviousResultsInOrder() {
    assertEquals(5.0, session.evaluate(" 2+3 \t"));
    assertEquals(10.0, session.evaluate("ans*2"));
    assertEquals(7.0, session.evaluate("7"));
    assertEquals(7.0, session.getLastResult());
    assertEquals(List.of(
        new HistoryEntry(" 2+3 \t", 5.0, AngleMode.DEG, null),
        new HistoryEntry("ans*2", 10.0, AngleMode.DEG, 5.0),
        new HistoryEntry("7", 7.0, AngleMode.DEG, 10.0)), session.getHistory());
  }

  @Test
  void preservesNegativeZeroInAnsAndHistory() {
    long negativeZeroBits = Double.doubleToRawLongBits(-0.0);

    assertEquals(negativeZeroBits, Double.doubleToRawLongBits(session.evaluate("-0.0")));
    assertEquals(negativeZeroBits, Double.doubleToRawLongBits(session.evaluate("ans")));
    assertEquals(negativeZeroBits, Double.doubleToRawLongBits(session.getLastResult()));
    assertEquals(negativeZeroBits, Double.doubleToRawLongBits(session.getHistory().getLast().result()));
    assertEquals(negativeZeroBits, Double.doubleToRawLongBits(session.getHistory().getLast().previousResult()));
  }

  @Test
  void leavesTheSessionIntactAfterSyntaxAndArithmeticErrors() {
    session.toggleAngleMode();
    session.evaluate("5");

    assertThrows(IllegalArgumentException.class, () -> session.evaluate("ans+"));
    assertEquals(5.0, session.getLastResult());
    assertEquals(List.of(new HistoryEntry("5", 5.0, AngleMode.RAD, null)), session.getHistory());

    ArithmeticException error = assertThrows(ArithmeticException.class, () -> session.evaluate("ans/0"));
    assertEquals("Division durch null ist nicht erlaubt.", error.getMessage());
    assertEquals(5.0, session.getLastResult());
    assertEquals(AngleMode.RAD, session.getAngleMode());
    assertEquals(List.of(new HistoryEntry("5", 5.0, AngleMode.RAD, null)), session.getHistory());
    assertEquals(10.0, session.evaluate("ans*2"));
  }

  @Test
  void resetsAnsWhileKeepingTheAngleModeAndHistory() {
    session.toggleAngleMode();
    session.evaluate("5");

    session.resetLastResult();

    assertNull(session.getLastResult());
    assertEquals(AngleMode.RAD, session.getAngleMode());
    assertThrows(IllegalArgumentException.class, () -> session.evaluate("ans"));
    assertEquals(7.0, session.evaluate("7"));
    assertEquals(List.of(
        new HistoryEntry("5", 5.0, AngleMode.RAD, null),
        new HistoryEntry("7", 7.0, AngleMode.RAD, null)), session.getHistory());
  }

  @Test
  void switchesBothWaysAndRecordsTheAngleModeUsedForEachResult() {
    double degrees = session.evaluate("sin(90)");
    assertEquals(1.0, degrees, TOLERANCE);
    assertEquals(AngleMode.RAD, session.toggleAngleMode());
    assertEquals(degrees, session.getLastResult());
    assertEquals(1, session.getHistory().size());

    double radians = session.evaluate("sin(90)");
    assertEquals(Math.sin(90), radians, TOLERANCE);
    assertEquals(AngleMode.DEG, session.toggleAngleMode());

    assertEquals(radians, session.getLastResult());
    assertEquals(List.of(
        new HistoryEntry("sin(90)", degrees, AngleMode.DEG, null),
        new HistoryEntry("sin(90)", radians, AngleMode.RAD, degrees)), session.getHistory());
  }

  @Test
  void keepsResultsModesAndHistoryIndependentAcrossSessions() {
    CalculatorSession other = new CalculatorSession();
    session.toggleAngleMode();
    session.evaluate("5");

    assertEquals(AngleMode.DEG, other.getAngleMode());
    assertNull(other.getLastResult());
    assertTrue(other.getHistory().isEmpty());
    assertThrows(IllegalArgumentException.class, () -> other.evaluate("ans"));
    other.evaluate("7");

    assertEquals(5.0, session.getLastResult());
    assertEquals(List.of(new HistoryEntry("5", 5.0, AngleMode.RAD, null)), session.getHistory());
    session.resetLastResult();
    assertEquals(7.0, other.getLastResult());
    assertEquals(List.of(new HistoryEntry("7", 7.0, AngleMode.DEG, null)), other.getHistory());
  }

  @Test
  void returnsAnUnmodifiableHistorySnapshot() {
    session.evaluate("5");
    List<HistoryEntry> snapshot = session.getHistory();
    HistoryEntry first = new HistoryEntry("5", 5.0, AngleMode.DEG, null);

    assertThrows(UnsupportedOperationException.class, () -> snapshot.add(first));
    assertThrows(UnsupportedOperationException.class, () -> snapshot.set(0, first));
    assertThrows(UnsupportedOperationException.class, () -> snapshot.removeFirst());
    assertEquals(List.of(first), session.getHistory());

    session.evaluate("ans+1");
    assertEquals(List.of(first), snapshot);
    assertEquals(List.of(first, new HistoryEntry("ans+1", 6.0, AngleMode.DEG, 5.0)), session.getHistory());
  }
}
