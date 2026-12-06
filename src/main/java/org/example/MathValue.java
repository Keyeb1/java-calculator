package org.example;

/** Unveränderlicher mathematischer Wert einer Berechnung. */
public sealed interface MathValue permits Scalar {
  default double asScalar() {
    return switch (this) {
      case Scalar scalar -> scalar.value();
    };
  }
}
