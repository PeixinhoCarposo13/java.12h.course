# Java in 12 Hours

Notes and exercises from my Java studies, organized by lesson.

## Lessons

| Lesson | Topic                                | Source Code                                                                                      |
| ------ | ------------------------------------ | ------------------------------------------------------------------------------------------------ |
| 1      | Console output and escape sequences  | [Main.java](class1/myFirstProgram/src/Main.java)                                                 |
| 2      | Variables and data types             | [variables.java](class2/variables/src/variables.java)                                            |
| 3      | Swapping variable values             | [switchVariables.java](class3/swithVariables/src/switchVariables.java)                           |
| 4      | User input with `Scanner`            | [userInput.java](class4/userInput/src/userInput.java)                                            |
| 5      | Expressions and arithmetic operators | [expression.java](class5/expression/src/expression.java)                                         |
| 6      | GUI with `JOptionPane`               | [interactBox.java](class6/interactBox/src/interactBox.java)                                      |
| 7      | Math operations and hypotenuse       | [math.java](class7/math/src/math.java), [hypotenuse.java](class7/hypotenuse/src/hypotenuse.java) |

## About Java

- Java is a general-purpose, object-oriented programming language.
- Java programs are compiled into bytecode that runs on the JVM.

## JDK, JRE and JVM

| Acronym | Full Name                | Description                                                             |
| ------- | ------------------------ | ----------------------------------------------------------------------- |
| **JDK** | Java Development Kit     | Tools for developing Java programs, including the compiler and runtime. |
| **JRE** | Java Runtime Environment | The JVM and libraries needed to run Java programs.                      |
| **JVM** | Java Virtual Machine     | Executes Java bytecode.                                                 |

## Console Output

| Method                   | Behavior                                               |
| ------------------------ | ------------------------------------------------------ |
| `System.out.print("")`   | Prints text to the console and stays on the same line. |
| `System.out.println("")` | Prints text to the console and moves to the next line. |

## Escape Sequences

| Sequence | Behavior                                              |
| -------- | ----------------------------------------------------- |
| `\n`     | Newline character: moves the cursor to the next line. |
| `\t`     | Tab character: moves the cursor to the next tab stop. |
| `\"`     | Escapes double quotes, allowing them to be printed.   |

## IDE Shortcut

Depending on your editor and installed extensions, typing `sysout` and pressing <kbd>Ctrl</kbd> + <kbd>Space</kbd> can suggest a snippet for `System.out.println()`.

## Variables

A variable stores a value or a reference that can be accessed by its name.

```java
int age = 25;
String name = "Alex";
```

## Data Types

| Data Type | Size          | Category  | Values or Precision                                               |
| --------- | ------------- | --------- | ----------------------------------------------------------------- |
| `boolean` | Not specified | Primitive | `true` or `false`                                                 |
| `byte`    | 1 byte        | Primitive | -128 to 127                                                       |
| `short`   | 2 bytes       | Primitive | -32,768 to 32,767                                                 |
| `int`     | 4 bytes       | Primitive | -2,147,483,648 to 2,147,483,647                                   |
| `long`    | 8 bytes       | Primitive | -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807           |
| `float`   | 4 bytes       | Primitive | Floating-point number with about 6–7 significant decimal digits   |
| `double`  | 8 bytes       | Primitive | Floating-point number with about 15–16 significant decimal digits |
| `char`    | 2 bytes       | Primitive | A single UTF-16 code unit, such as `'A'`                          |
| `String`  | Varies        | Reference | A sequence of characters, such as `"Hello World"`                 |

The sizes above describe primitive values. Java does not specify a fixed storage size for `boolean`, and a `String` object's size depends on its contents and implementation.

Use the `L` suffix for `long` literals and the `f` suffix for `float` literals:

```java
long population = 10000000000L;
float price = 10.5f;
```

## Swapping Variables

Use a temporary variable to preserve one value while swapping two variables:

```java
String a = "water";
String b = "fire";

String temp = a;
a = b;
b = temp;
```

After the swap, `a` contains `"fire"` and `b` contains `"water"`.

## User Input with Scanner

`Scanner` is a class from the `java.util` package that can read user input from `System.in`.

Add the import at the top of the file:

```java
import java.util.Scanner;
```

Create a scanner inside the `main` method and use it to read input:

```java
Scanner sc = new Scanner(System.in);

System.out.print("Enter your name: ");
String name = sc.nextLine();

System.out.print("Enter your age: ");
int age = sc.nextInt();
sc.nextLine(); // Consume the rest of the line, including the newline.

System.out.println("Hello, " + name + "!");
System.out.println("You are " + age + " years old.");

sc.close();
```

| Method          | Behavior                                                            |
| --------------- | ------------------------------------------------------------------- |
| `sc.nextLine()` | Reads the rest of the current line and consumes the line separator. |
| `sc.nextInt()`  | Reads the next token as an integer.                                 |
| `sc.close()`    | Closes the scanner and its input source.                            |

After `nextInt()`, the rest of the line, including the newline from pressing Enter, remains unread. If you want to read text from the next line with `nextLine()`, first call `sc.nextLine()` to consume that remainder. The example includes this step for practice, even though it does not read another line afterward.

Close the scanner when input is no longer needed. Closing a scanner connected to `System.in` also closes `System.in`.

## Expressions and Operators

An arithmetic expression combines operands and operators to produce a value. Operands are the values or variables used in the calculation, and operators specify the operation to perform.

In `friend + 1`, `friend` and `1` are the operands, and `+` is the operator.

### Arithmetic Operators

| Operator | Operation      | Example  | Result |
| -------- | -------------- | -------- | ------ |
| `+`      | Addition       | `10 + 1` | `11`   |
| `-`      | Subtraction    | `10 - 1` | `9`    |
| `*`      | Multiplication | `10 * 2` | `20`   |
| `/`      | Division       | `10 / 2` | `5`    |
| `%`      | Remainder      | `10 % 3` | `1`    |

The `%` operator returns the remainder of a division. For example, dividing `10` by `3` leaves a remainder of `1`.

Use `=` to assign the result of an expression to a variable:

```java
int friend = 10;
friend = friend + 1; // friend now contains 11.
```

### Increment and Decrement

Use `++` to increase a variable by `1` and `--` to decrease it by `1`:

```java
int friend = 10;

friend++; // friend now contains 11.
friend--; // friend now contains 10.
```

When used as standalone statements, `friend++` has the same effect as `friend = friend + 1`, and `friend--` has the same effect as `friend = friend - 1`.

### Integer Division and Casting

When both operands are integers, `/` performs integer division and discards the fractional part, truncating toward zero. For example, `5 / 2` produces `2`.

Cast one operand to `double` before dividing to perform floating-point division:

```java
int whole = 5 / 2;              // 2
double truncated = 5 / 2;       // 2.0
double result = (double) 5 / 2; // 2.5
```

Assigning the result to a `double` does not change how the division is performed. The cast must happen before the division to preserve the fractional part.

## GUI with JOptionPane

A GUI (Graphical User Interface) lets users interact with visual elements such as windows, buttons, and dialog boxes.

`JOptionPane` is a class from the `javax.swing` package that provides dialog boxes for reading input and displaying messages.

Add the import at the top of the file:

```java
import javax.swing.JOptionPane;
```

Use the following methods inside the `main` method to ask for a name, age, and height:

```java
String name = JOptionPane.showInputDialog("Enter your name: ");
JOptionPane.showMessageDialog(null, "Hello " + name + "!");

int age = Integer.parseInt(JOptionPane.showInputDialog("Enter your age: "));
JOptionPane.showMessageDialog(null, "You are " + age + " years old.");

double height = Double.parseDouble(JOptionPane.showInputDialog("Enter your height in meters: "));
JOptionPane.showMessageDialog(null, "You are " + height + " meters tall.");
```

| Method                                         | Behavior                                                                                                     |
| ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `JOptionPane.showInputDialog(message)`         | Displays an input dialog and returns the entered text as a `String`, or `null` if canceled.                  |
| `JOptionPane.showMessageDialog(null, message)` | Displays a message dialog. The first argument specifies the parent component; `null` means none is supplied. |
| `Integer.parseInt(text)`                       | Converts a string containing a valid integer, such as `"25"`, to an `int`.                                   |
| `Double.parseDouble(text)`                     | Converts a string containing a valid floating-point number, such as `"1.75"`, to a `double`.                 |

### Converting Text to Numbers

`showInputDialog()` returns text even when the user types a number. Use `Integer.parseInt()` or `Double.parseDouble()` to turn that text into a numeric value.

Parsing converts text into a number. The numeric cast from lesson 5, such as `(double) 5`, converts a value that is already numeric to another numeric type.

Use a dot as the decimal separator when entering a height, such as `1.75`. The example assumes valid input; invalid numbers or canceled numeric input dialogs can cause errors during conversion.

## Math Operations

The `Math` class provides methods for common mathematical operations. It belongs to `java.lang`, which is imported automatically, so no explicit import is needed.

The examples below use the same values as the lesson:

```java
double x = 3.14;
double y = -10;
```

| Method         | Behavior                                                            | Example          | Result                |
| -------------- | ------------------------------------------------------------------- | ---------------- | --------------------- |
| `Math.max()`   | Returns the greater of two values.                                  | `Math.max(x, y)` | `3.14`                |
| `Math.min()`   | Returns the smaller of two values.                                  | `Math.min(x, y)` | `-10.0`               |
| `Math.abs()`   | Returns the absolute value.                                         | `Math.abs(y)`    | `10.0`                |
| `Math.sqrt()`  | Returns the square root.                                            | `Math.sqrt(x)`   | Approximately `1.772` |
| `Math.round()` | Rounds to the nearest integer; ties round toward positive infinity. | `Math.round(x)`  | `3`                   |
| `Math.ceil()`  | Rounds up, toward positive infinity.                                | `Math.ceil(x)`   | `4.0`                 |
| `Math.floor()` | Rounds down, toward negative infinity.                              | `Math.floor(x)`  | `3.0`                 |

With a `double` argument, `Math.round()` returns a `long`. Both `Math.ceil()` and `Math.floor()` return a `double`, even when the result is a whole number.

The lesson also calls `Math.sqrt(y)`. Since `y` is negative, the result is `NaN` (Not a Number): a negative number has no real square root.

### Calculating the Hypotenuse

For a right triangle with legs `a` and `b`, the Pythagorean theorem gives `c² = a² + b²`, where `c` is the hypotenuse. Use `Math.sqrt()` to calculate its length:

```java
double a = 3.0;
double b = 4.0;
double c = Math.sqrt(a * a + b * b);

System.out.println("The length of the hypotenuse is: " + c); // 5.0
```

The lesson's interactive exercise reads both side lengths with `Scanner.nextDouble()`, calculates the hypotenuse, displays the result, and closes the scanner. Entering `3` and `4` produces a hypotenuse of `5.0`.
