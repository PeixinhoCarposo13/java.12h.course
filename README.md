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
| 8      | Random values with `Random`          | [randomValues.java](class8/randomValues/src/randomValues.java)                                 |
| 9      | `if`, `else if`, and `else`           | [ifElse.java](class9/ifElse/src/ifElse.java) |
| 10     | `switch` statements                  | [switchStatement.java](class10/switchStatement/src/switchStatement.java) |
| 11     | Logical operators                    | [logicalOperators.java](class11/logicalOperators/src/logicalOperators.java) |
| 12     | `while` and `do-while` loops          | [whileLoop.java](class12/whileLoop/src/whileLoop.java) |
| 13     | `for` loops                          | [forLoop.java](class13/forLoop/src/forLoop.java) |
| 14     | Nested loops                         | [nestedLoop.java](class14/nestedLoop/src/nestedLoop.java) |
| 15     | Arrays                               | [arraysJava.java](class15/arraysJava/src/arraysJava.java) |
| 16     | Two-dimensional arrays               | [twoDArray.java](class16/2DArray/src/twoDArray.java) |
| 17     | String methods                       | [stringMethods.java](class17/stringMethods/src/stringMethods.java) |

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

## Random Values

The `Random` class from the `java.util` package generates pseudorandom values, including integers, doubles, and booleans.

Add the import at the top of the file:

```java
import java.util.Random;
```

Create a generator inside the `main` method and use it to generate values:

```java
Random rand = new Random();

int x = rand.nextInt(10);
int y = rand.nextInt(10) + 1;
double z = rand.nextDouble();
Boolean b = rand.nextBoolean();
```

| Expression | Result Type | Possible Values |
| --- | --- | --- |
| `rand.nextInt(10)` | `int` | Integers from `0` through `9`. |
| `rand.nextInt(10) + 1` | `int` | Integers from `1` through `10`. |
| `rand.nextDouble()` | `double` | Values greater than or equal to `0.0` and less than `1.0`. |
| `rand.nextBoolean()` | `boolean` | `true` or `false`. |

`nextInt(bound)` requires a positive bound and includes `0` while excluding the bound. Adding `1` to `nextInt(10)` shifts the range from `0–9` to `1–10`.

`nextDouble()` includes `0.0` and excludes `1.0`. Generated values may repeat, and the output can vary between runs.

`nextBoolean()` returns a primitive `boolean`. The lesson stores it in a `Boolean`, the corresponding wrapper class; Java performs this conversion automatically through autoboxing.

## If Statements

An `if` statement executes a block of code when its condition is `true`. In an `if` / `else if` / `else` chain, Java checks conditions from top to bottom and executes only the first matching branch.

| Keyword | Behavior |
| --- | --- |
| `if` | Checks the first condition and executes its block if the condition is `true`. |
| `else if` | Checks another condition if all previous conditions were `false`. |
| `else` | Executes its block if none of the preceding conditions were `true`. |

The age example uses `>=`, meaning "greater than or equal to." Check the highest age threshold first:

```java
int age = 12;

if (age >= 60) {
    System.out.println("You are a senior citizen.");
} else if (age >= 18) {
    System.out.println("You are an adult.");
} else {
    System.out.println("You are not an adult.");
}
```

With `age = 12`, the `else` branch prints `You are not an adult.` An age of `18` matches the adult branch, and an age of `60` matches the senior branch.

Order matters: checking `age >= 18` before `age >= 60` would prevent the senior branch from running, because every age of `60` or more also satisfies the first condition. The example above uses the corrected order for the lesson's age checks.

## Switch Statements

A `switch` statement selects a starting point based on the value of an expression. The lesson uses an integer to select a day of the week.

| Keyword | Behavior |
| --- | --- |
| `switch` | Evaluates the value to compare against the case labels. |
| `case` | Marks the code to execute when its value matches. |
| `break` | Exits the switch after the selected case. |
| `default` | Handles a value that does not match any case. |

```java
int day = 3;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    case 4:
        System.out.println("Thursday");
        break;
    case 5:
        System.out.println("Friday");
        break;
    case 6:
        System.out.println("Saturday");
        break;
    case 7:
        System.out.println("Sunday");
        break;
    default:
        System.out.println("Invalid day");
}
```

With `day = 3`, the program prints `Wednesday`. Values outside `1–7` reach `default` and print `Invalid day`.

In this colon-style switch, omitting a `break` allows execution to continue into the following cases, even if their labels do not match. This behavior is called fall-through.

## Logical Operators

Logical operators combine or negate boolean expressions, producing a `boolean` result.

| Operator | Name | Behavior |
| --- | --- | --- |
| `&&` | AND | Returns `true` when both conditions are `true`. |
| `\|\|` | OR | Returns `true` when at least one condition is `true`, including when both are `true`. |
| `!` | NOT | Reverses a boolean value: `true` becomes `false`, and `false` becomes `true`. |

```java
int temperature = 22;
int humidity = 80;

if (temperature > 20 && humidity > 70) {
    System.out.println("It's hot and humid.");
}
if (temperature > 20 || humidity > 70) {
    System.out.println("It's either hot or humid.");
}
if (!(temperature < 20)) {
    System.out.println("It's not cold.");
}
```

All three conditions are `true` for these values. Each `if` is independent, so the program prints all three messages. The condition `!(temperature < 20)` is true when the temperature is greater than or equal to `20`.

`&&` and `||` use short-circuit evaluation: `&&` checks its right-hand condition only when the left-hand condition is `true`, and `||` checks its right-hand condition only when the left-hand condition is `false`.

## While and Do-While Loops

A loop repeats a block of code while its condition remains `true`.

| Loop | When the Condition Is Checked | Minimum Number of Executions |
| --- | --- | --- |
| `while` | Before each execution of the body. | Zero: the body is skipped if the condition starts as `false`. |
| `do-while` | After each execution of the body. | One: the body runs before the first condition check. |

### Counting with While

```java
int i = 1;

while (i <= 10) {
    System.out.println(i);
    i++;
}
```

The loop prints the numbers `1` through `10`, each on its own line. After the last increment, `i` becomes `11`, so `i <= 10` is `false` and the loop ends. Without `i++`, this example would keep printing `1` indefinitely.

### Reading Input with Do-While

Import `java.util.Scanner` at the top of the file, then place this code inside `main`:

```java
Scanner sc = new Scanner(System.in);
String name;

do {
    System.out.println("What is your name?");
    name = sc.nextLine();
} while (name.isEmpty());

System.out.println("Hello " + name);
```

The prompt appears at least once. Pressing Enter without typing a name produces an empty string, so `name.isEmpty()` is `true` and the loop asks again. Once the user enters a nonempty string, the loop ends and the greeting is printed.

`isEmpty()` checks whether a string has zero characters; a string containing only spaces is nonempty. A `do-while` statement ends with a semicolon after its condition: `} while (name.isEmpty());`.

## For Loops

A `for` loop groups initialization, a condition, and an update in one statement. It is useful for counting or repeating an operation a known number of times.

```java
for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}
```

| Part | Example | When It Runs |
| --- | --- | --- |
| Initialization | `int i = 1` | Once, before the first condition check. |
| Condition | `i <= 10` | Before each iteration; the body runs only if it is `true`. |
| Update | `i++` | After each execution of the body. |

The example prints `1` through `10`, each on its own line. After printing `10`, the update makes `i` equal to `11`, and the next condition check ends the loop. If the initial condition is `false`, the body does not run.

## Nested Loops

A nested loop is a loop inside another loop. In this example, the outer loop selects a row, and the inner loop visits each column in that row:

```java
int rows = 3;
int columns = 3;

for (int i = 0; i < rows; i++) {
    for (int j = 0; j < columns; j++) {
        System.out.print("(" + i + ", " + j + ") ");
    }
    System.out.println();
}
```

Output:

```text
(0, 0) (0, 1) (0, 2)
(1, 0) (1, 1) (1, 2)
(2, 0) (2, 1) (2, 2)
```

The inner counter `j` starts again at `0` for every new row. With three rows and three columns, the inner body runs nine times. `print()` keeps the coordinates on the same line, and `println()` after the inner loop starts the next row.

## Arrays

An array stores a fixed number of elements of one declared type. Each element is accessed by an index, starting at `0` and ending at `length - 1`.

### Creating and Filling an Array

```java
int[] numbers = new int[5];

for (int i = 0; i < numbers.length; i++) {
    numbers[i] = i;
}

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

`new int[5]` creates five elements initially set to `0`. The first loop assigns the values `0` through `4`, and the second loop prints them, each on its own line.

| Expression | Meaning |
| --- | --- |
| `numbers.length` | The number of elements: `5`. |
| `numbers[0]` | The first element. |
| `numbers[4]` | The last element in this array. |
| `numbers[i] = i` | Assigns the value of `i` to the element at index `i`. |

Array `length` is a field, so it has no parentheses. Use `i < numbers.length` when visiting the elements: index `numbers.length` is outside the array and would cause an `ArrayIndexOutOfBoundsException`.

### Initializing a String Array

Use an array initializer when the values are already known:

```java
String[] names = { "Bob", "John", "Steve", "Mary" };

for (int i = 0; i < names.length; i++) {
    System.out.println(names[i]);
}
```

This array has four elements, with indexes `0` through `3`. The loop prints `Bob`, `John`, `Steve`, and `Mary`, each on its own line.

## Two-Dimensional Arrays

A two-dimensional array is an array of arrays. The lesson uses it to store values in rows and columns, accessed with `array[row][column]`.

```java
int[][] numbers = new int[3][3];
int n = 0;

for (int i = 0; i < numbers.length; i++) {
    for (int j = 0; j < numbers[i].length; j++) {
        numbers[i][j] = n;
        n++;
        System.out.print(numbers[i][j] + " ");
    }
    System.out.println();
}
```

| Expression | Meaning |
| --- | --- |
| `new int[3][3]` | Creates three rows, each containing three integers initially set to `0`. |
| `numbers.length` | The number of rows: `3`. |
| `numbers[i].length` | The number of elements in row `i`: `3` in this example. |
| `numbers[i][j]` | The element at row `i` and column `j`, using indexes that start at `0`. |

The counter `n` increases across all rows, filling the array with `0` through `8`. The output is:

```text
0 1 2
3 4 5
6 7 8
```

### Initializing a Two-Dimensional String Array

Each inner pair of braces defines a row:

```java
String[][] names = {
    { "Bob", "John", "Steve" },
    { "Mary", "Sally", "Sue" },
    { "Tom", "Jerry", "Spike" }
};

for (int i = 0; i < names.length; i++) {
    for (int j = 0; j < names[i].length; j++) {
        System.out.print(names[i][j] + " ");
    }
    System.out.println();
}
```

Output:

```text
Bob John Steve
Mary Sally Sue
Tom Jerry Spike
```

Each row is itself an array, so the inner loop uses `names[i].length` to visit the columns of the current row. The `println()` after the inner loop separates the printed rows.

## String Methods

`String` provides methods for comparing, inspecting, and transforming text. The examples below use the same strings as the lesson:

```java
String name = "Henry";
String name2 = "     Henry     ";
```

| Expression | Return Type | Behavior | Result |
| --- | --- | --- | --- |
| `name.equals("Henry")` | `boolean` | Compares string contents, including letter case. | `true` |
| `name.equalsIgnoreCase("henry")` | `boolean` | Compares string contents while ignoring letter case. | `true` |
| `name.length()` | `int` | Counts UTF-16 code units; each letter in this example uses one. | `5` |
| `name.charAt(0)` | `char` | Returns the UTF-16 code unit at the given index. | `'H'` |
| `name.indexOf("e")` | `int` | Finds the index of the first occurrence of the given text. | `1` |
| `name.isEmpty()` | `boolean` | Checks whether the string has length `0`. | `false` |
| `name.toUpperCase()` | `String` | Returns the text in uppercase. | `"HENRY"` |
| `name.toLowerCase()` | `String` | Returns the text in lowercase. | `"henry"` |
| `name2.trim()` | `String` | Removes leading and trailing spaces and other characters up to U+0020. | `"Henry"` |
| `name.replace("H", "J")` | `String` | Replaces every occurrence of the given literal text. | `"Jenry"` |

String indexes start at `0`. A valid `charAt()` index is less than `length()`, and `indexOf()` returns `-1` when the requested text is not found. Arrays use the field `.length`, while strings use the method `.length()`.

Strings are immutable: methods such as `toUpperCase()`, `trim()`, and `replace()` return a result without changing the original string. Store the returned value in a variable to use the transformed text, as the lesson does with `result7` through `result10`.
