package org.example;

/** Einzelne endliche Zahl einschließlich vorzeichenbehafteter Null. */
public record Scalar(double value) implements MathValue {
  public Scalar {
    if (!Double.isFinite(value)) {
      throw new IllegalArgumentException("Ein Skalar muss endlich sein.");
    }
  }
}
