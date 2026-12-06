package org.example;

import java.io.PrintStream;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Calculator {

  static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      run(scanner, System.out);
    }
  }

  static void run(Scanner scanner, PrintStream output) {
    showWelcomeMessage(output);
    CalculatorSession session = new CalculatorSession();
    output.println("Aktueller Winkelmodus: " + session.getAngleMode());

    try {
      while (true) {
        output.print("Gib einen Rechenausdruck ein: ");
        String expression = readLine(scanner);
        if (expression.strip().equals("mode")) {
          output.println("Aktueller Winkelmodus: " + session.toggleAngleMode());
          continue;
        }

        try {
          MathValue result = session.evaluateValue(expression);
          output.print("Das Ergebnis ist: ");
          printValue(output, result);
        } catch (IllegalArgumentException | ArithmeticException exception) {
          output.println("Fehler: " + exception.getMessage());
        }

        String choice = getValidNextAction(scanner, output, session);
        if (choice.equals("3")) {
          return;
        }
        if (choice.equals("1")) {
          output.print("Aktuelles Ergebnis: ");
          printValue(output, session.getLastValue());
          output.println("Verwende ans im nächsten Ausdruck für dieses Ergebnis. "
              + "Ohne ans wird der Ausdruck eigenständig ausgewertet.");
        } else {
          session.resetLastResult();
        }
      }
    } catch (EndOfInputException exception) {
      output.println();
      output.println("Eingabe beendet. Taschenrechner wird beendet.");
    }
  }

  private static void printValue(PrintStream output, MathValue number) {
    output.println(formatValue(number));
  }

  private static String formatValue(MathValue value) {
    double number = value.asScalar();
    return number % 1 == 0
        ? String.format(Locale.US, "%.0f", number)
        : Double.toString(number);
  }

  private static String formatHistoryEntry(HistoryEntry entry) {
    String context = entry.angleMode().toString();
    if (entry.previousValue() != null) {
      context += ", ans=" + formatValue(entry.previousValue());
    }
    return entry.expression() + " [" + context + "] = " + formatValue(entry.value());
  }

  private static void showHistory(PrintStream output, List<HistoryEntry> history) {
    output.println();
    output.println("Rechenverlauf:");
    if (history.isEmpty()) {
      output.println("Noch keine erfolgreichen Berechnungen.");
    } else {
      for (int index = 0; index < history.size(); index++) {
        output.println((index + 1) + ". " + formatHistoryEntry(history.get(index)));
      }
    }
  }

  private static void showWelcomeMessage(PrintStream output) {
    output.println("""
        Willkommen beim Java-Taschenrechner!
        Gib einen vollständigen Rechenausdruck ein und drücke Enter.

        Zum Einstieg
          3+4*2       = 11   Punkt vor Strich
          (3+4)*2     = 14   Klammern ändern die Reihenfolge
          Operatoren: +, -, *, /

        Zahlen und Schreibweise
          Dezimalpunkt: 3.14, .5, 3.; wissenschaftliche Schreibweise: 1.25e-7.
          Kommas trennen Funktionsargumente, z. B. power(2,3).
          Multiplikation immer mit * schreiben, z. B. 2*pi.
          Konstanten: pi/PI/Pi und e/E (Groß-/Kleinschreibung ist egal).
          Funktionsnamen und ans werden kleingeschrieben.

        Funktionen
          sqrt(x)                         Quadratwurzel
          root(x,n)                       n-te Wurzel, z. B. root(27,3) = 3
          power(x,y)                      Potenz, z. B. power(2,3) = 8
          abs(x)                          Betrag
          sin(x), cos(x), tan(x)           Sinus, Kosinus, Tangens
          log(x)                          Logarithmus zur Basis 10
          ln(x)                           Natürlicher Logarithmus
          factorial(x)                    Fakultät, ganze Zahlen von 0 bis 20
          percent(prozentsatz,grundwert)   Prozentwert: percent(10,500) = 50
          mod(zahl,divisor)                Modulo mit positivem Divisor
                                          Beispiel: mod(-17,5) = 3

        Weiterrechnen und Verlauf
          ans verwendet das letzte erfolgreiche Ergebnis.
          Menüoption 1: Mit dem Ergebnis weiterrechnen, z. B. ans*2.
          Menüoption 2: Letztes Ergebnis löschen; der Verlauf bleibt erhalten.
          Menüoption 3: Taschenrechner beenden.
          Menüoption 4: Verlauf der aktuellen Sitzung anzeigen.

        Winkelmodus
          mode an der Ausdrucksabfrage wechselt zwischen DEG und RAD.
          DEG = Grad, RAD = Radiant. Der Startmodus ist DEG.

        Grenzen pro Ausdruck
          256 Zeichen einschließlich Leerzeichen
          50 Operationen einschließlich Operatoren, Vorzeichen und Funktionsaufrufen
          16 gleichzeitig offene Klammerebenen
        """);
  }

  private static String getValidNextAction(Scanner scanner, PrintStream output,
      CalculatorSession session) {
    boolean hasResult = session.getLastValue() != null;
    while (true) {
      output.println();
      output.println("Was möchtest du als Nächstes tun?");
      if (hasResult) {
        output.println("1. Mit dem Ergebnis weiterrechnen");
      }
      output.println("2. Neue Berechnung starten");
      output.println("3. Taschenrechner beenden");
      output.println("4. Verlauf anzeigen");
      output.print("Deine Auswahl: ");

      String choice = readLine(scanner).strip();
      if (choice.equals("4")) {
        showHistory(output, session.getHistory());
        continue;
      }
      if (choice.equals("2") || choice.equals("3") || (hasResult && choice.equals("1"))) {
        return choice;
      }
      output.println(hasResult ? "Bitte wähle 1, 2, 3 oder 4." : "Bitte wähle 2, 3 oder 4.");
    }
  }

  private static String readLine(Scanner scanner) {
    if (!scanner.hasNextLine()) {
      throw new EndOfInputException();
    }
    return scanner.nextLine();
  }

  /** Internes Signal für ein kontrolliertes Ende der Konsoleneingabe. */
  private static final class EndOfInputException extends RuntimeException {
  }
}
