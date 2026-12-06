package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MathValueTest {
  @Test
  void rejectsNonFiniteValues() {
    for (double value : new double[]{Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
      assertThrows(IllegalArgumentException.class, () -> new Scalar(value));
    }
  }

  @Test
  void evaluatesTypedExpressionsWithAndWithoutContext() {
    var evaluator = new ExpressionEvaluator();
    assertEquals(new Scalar(14), evaluator.evaluateValue("(3+4)*2"));
    assertEquals(new Scalar(6), evaluator.evaluateValue("sin(pi/2)+ans", AngleMode.RAD, new Scalar(5)));
  }

  @Test
  void sharesSignedZeroAndHistoryAcrossBothApis() {
    var session = new CalculatorSession();
    assertNull(session.getLastValue());
    assertEquals(new Scalar(-0.0), session.evaluateValue("-0"));
    assertThrows(ArithmeticException.class, () -> session.evaluateValue("ans/0"));
    assertEquals(-0.0, session.evaluate("ans"));
    assertEquals(new Scalar(-0.0), session.getHistory().getLast().previousValue());
    assertEquals(new Scalar(-0.0), session.getLastValue());
    session.resetLastResult();
    assertNull(session.getLastValue());
    assertEquals(2, session.getHistory().size());
  }
}
