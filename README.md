# Java Calculator

A Java 25 console calculator that is gradually developing into a scientific calculator, with a longer-term goal of becoming a modern, interactive application with AI and LLM capabilities.

I started this project to refresh and deepen my Java knowledge after completing my Computer Science degree. Building a real application in small steps helps me connect language fundamentals with refactoring, testing and maintainable code.

## Project Goals

- Strengthen my Java skills through practical development.
- Add useful mathematical features incrementally.
- Practice clear responsibilities, automated testing and professional Git and GitHub workflows.
- Build a foundation for future interactive and conversational interfaces.

## Current Features

Enter a complete expression on one line. Multiplication and division take precedence over addition and subtraction. Use parentheses to change the order.

| Expression | Result | What it shows |
| --- | --- | --- |
| `3+4*2` | 11 | Operator precedence |
| `(3+4)*2` | 14 | Grouping |
| `root(27,3)` | 3 | Positive integer root index |
| `percent(10,500)` | 50 | Percentage first, base second |
| `mod(-17,5)` | 3 | Modulo with a positive divisor |
| `sin(pi/2)` | 1 | Radians after switching to RAD |

### Expression reference

- Use `+`, `-`, `*` and `/`. Write multiplication explicitly, as in `2*pi`.
- Use a decimal point and optional scientific notation, such as `.5` or `1.25e-7`. Commas separate arguments.
- Constants `pi` and `e` ignore case. Write function names and `ans` in lowercase.
- Use `sqrt(x)`, `root(x,n)`, `abs(x)`, `power(x,y)`, `log(x)` (base 10), `ln(x)` or `factorial(x)` (integers 0 through 20).
- The active angle mode applies to `sin(x)`, `cos(x)` and `tan(x)`. Functions accept nested expressions such as `sqrt(power(3,2)+power(4,2))`.
- Each expression allows 256 characters including spaces, 50 operations (binary operators, unary signs and function calls) and 16 nested parenthesis levels. An exponent sign in scientific notation does not count as an operation.

Calculations use finite `double` values. Invalid domains, division by zero and non-finite results produce errors. Tangent detection has limits for very large angles and different rounding paths. Percentage and modulo use exact intermediate arithmetic on the supplied binary values. A modulo result just below the divisor can round up to it.

## Technologies

### Currently Used

| Technology | Role |
| --- | --- |
| Java 25 | Application language and target release; Eclipse Temurin is used locally |
| Maven | Build and dependency management, with the Maven Compiler and Surefire plugins |
| JUnit 5 / Jupiter 5.14.4 | Automated unit tests and console interaction tests |
| IntelliJ IDEA | Development environment |
| Git | Version control and incremental commits |
| [GitHub](https://github.com/Keyeb1/java-calculator) | Repository hosting and development history |

### Possible Future Technologies

UI tooling, API clients and LLM integration libraries may be added as the application evolves. Specific frameworks and AI providers will depend on actual requirements; the roadmap does not commit to particular products.

## Concepts Practiced

- **Java fundamentals:** Variables, data types, arithmetic, console input with `Scanner`, methods, parameters and return values.
- **Control flow and validation:** Conditionals, `switch`, loops and reusable input helpers.
- **Object-oriented programming and separation of concerns:** A dedicated calculation engine used by the console application.
- **Exception handling:** Reporting invalid operands and mathematical operations through exceptions and handling them in the console dialog.
- **State management:** Tracking the last valid result and angle mode, preserving results after errors and resetting them for new calculations.
- **Testing with JUnit:** Assertions, exception tests, parameterized tests and floating-point comparisons with appropriate tolerances.
- **Testable console interaction:** Supplying input and capturing output without replacing global console streams.
- **Lambda expressions:** Exception assertions and processing captured test output.
- **Incremental refactoring:** Extracting calculation logic and extending behavior in small, tested steps.
- **Git and GitHub workflows:** Tracking changes through commits and maintaining a hosted repository.

## Running the Project

### Prerequisites

- JDK 25, for example Eclipse Temurin 25.
- Maven available on the command line for the commands below.
- Git to clone the repository.
- IntelliJ IDEA or another Java IDE is optional.

Make sure `JAVA_HOME` and the Java executable on your `PATH` point to JDK 25. Check the Java version used by both the shell and Maven:

```sh
java -version
mvn -version
```

### Clone and Run

```sh
git clone https://github.com/Keyeb1/java-calculator
cd java-calculator
mvn compile
java -cp target/classes org.example.Calculator
```

Alternatively, open the repository as a Maven project in IntelliJ IDEA, select JDK 25 as both the Project SDK and Maven Runner JRE, and run the `main` method in `Calculator.java`.

### Using the Console

The prompts are in German. At the expression prompt, type a calculation and press Enter. Enter `mode` on its own to switch between DEG (degrees, the default) and RAD (radians). This preserves the last result and adds no history entry.

| Menu choice | Effect |
| --- | --- |
| 1 | Keep the last successful result. Use `ans` explicitly to refer to it. Only available with a saved result. |
| 2 | Clear `ans` while keeping the angle mode and history. |
| 3 | Exit. Session history ends here. |
| 4 | Show successful calculations with their angle mode and previous result when available, then return to the menu. |

Errors preserve the previous result and history. For a quick walkthrough, enter each line below separately in a fresh session.

```text
percent(10,500)
1
ans*2
2
mode
sin(pi/2)
4
3
```

The history should show results of 50, 100 and 1 in that order. The last entry uses RAD and has no previous result.

### Running the Tests

From the project root, run:

```sh
mvn test
```

Maven compiles the application and test sources, then runs the JUnit Jupiter tests through Surefire. Test reports are written to `target/surefire-reports/`. The same `test` lifecycle phase can also be run from IntelliJ IDEA's Maven tool window.

## Project Structure

```text
pom.xml
src/
  main/java/org/example/
    Calculator.java               Console input and formatting
    CalculatorSession.java        Last result, angle mode and history
    HistoryEntry.java             Immutable calculation record
    ExpressionEvaluator.java      Expression parsing and evaluation
    CalculatorEngine.java         Arithmetic and validation
    AngleMode.java                DEG and RAD handling
  test/java/org/example/
    CalculatorTest.java
    CalculatorSessionTest.java
    ExpressionEvaluatorTest.java
    CalculatorEngineTest.java
```

## Roadmap

### Phase 1 — Java Fundamentals

- [x] Build a console calculator with arithmetic, validation and repeated calculations.

### Phase 2 — Scientific Calculator & Software Engineering

- [x] Set up Java 25, Maven and JUnit tests for the engine, evaluator, session and console.
- [x] Parse complete expressions with precedence, parentheses, constants and scientific notation.
- [x] Support roots, powers, absolute values, trigonometry, logarithms, factorials, percentages and modulo.
- [x] Separate session state and structured history from console interaction. Support `ans` and DEG/RAD switching.

### Phase 3 — Application Evolution

- [ ] Automate tests in continuous integration.
- [ ] Introduce typed results for scalars, vectors and matrices.
- [ ] Add vector and matrix arithmetic and solve linear systems.
- [ ] Refine the architecture and input handling as requirements grow.
- [ ] Build a modern, interactive user interface.
- [ ] Explore application APIs and integration with external services.

### Phase 4 — AI & LLM Integration

- [ ] Accept natural-language mathematical input.
- [ ] Support conversational interaction.
- [ ] Integrate an LLM through an API.
- [ ] Translate language requests into validated operations executed by the calculation engine.
- [ ] Offer explanations based on the calculations performed by the application.

## Long-Term Vision

The long-term goal is a calculator that people can interact with through natural language and conversation. An LLM would help interpret requests and communicate results, while the application would validate and execute the mathematical operations through its own deterministic calculation logic.

**AI and LLM features are not implemented yet.** The current application is a scientific console calculator. UI, API and language-model integration remain future development directions.

## Why This Project?

This is a personal learning and portfolio project. The repository records how the application and my software engineering skills develop together, from Java fundamentals toward a more structured and interactive application.
