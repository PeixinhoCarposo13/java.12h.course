# Java in 12 Hours

Notes and exercises from my Java studies, organized by lesson.

## Lessons

| Lesson | Topic | Source Code |
| --- | --- | --- |
| 1 | Console output and escape sequences | [Main.java](class1/myFirstProgram/src/Main.java) |
| 2 | Variables and data types | [variables.java](class2/variables/src/variables.java) |
| 3 | Swapping variable values | [switchVariables.java](class3/swithVariables/src/switchVariables.java) |
| 4 | User input with `Scanner` | [userInput.java](class4/userInput/src/userInput.java) |

## About Java

- Java is a general-purpose, object-oriented programming language.
- Java programs are compiled into bytecode that runs on the JVM.

## JDK, JRE and JVM

| Acronym | Full Name | Description |
| --- | --- | --- |
| **JDK** | Java Development Kit | Tools for developing Java programs, including the compiler and runtime. |
| **JRE** | Java Runtime Environment | The JVM and libraries needed to run Java programs. |
| **JVM** | Java Virtual Machine | Executes Java bytecode. |

## Console Output

| Method | Behavior |
| --- | --- |
| `System.out.print("")` | Prints text to the console and stays on the same line. |
| `System.out.println("")` | Prints text to the console and moves to the next line. |

## Escape Sequences

| Sequence | Behavior |
| --- | --- |
| `\n` | Newline character: moves the cursor to the next line. |
| `\t` | Tab character: moves the cursor to the next tab stop. |
| `\"` | Escapes double quotes, allowing them to be printed. |

## IDE Shortcut

Depending on your editor and installed extensions, typing `sysout` and pressing <kbd>Ctrl</kbd> + <kbd>Space</kbd> can suggest a snippet for `System.out.println()`.

## Variables

A variable stores a value or a reference that can be accessed by its name.

```java
int age = 25;
String name = "Alex";
```

## Data Types

| Data Type | Size | Category | Values or Precision |
| --- | --- | --- | --- |
| `boolean` | Not specified | Primitive | `true` or `false` |
| `byte` | 1 byte | Primitive | -128 to 127 |
| `short` | 2 bytes | Primitive | -32,768 to 32,767 |
| `int` | 4 bytes | Primitive | -2,147,483,648 to 2,147,483,647 |
| `long` | 8 bytes | Primitive | -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 |
| `float` | 4 bytes | Primitive | Floating-point number with about 6–7 significant decimal digits |
| `double` | 8 bytes | Primitive | Floating-point number with about 15–16 significant decimal digits |
| `char` | 2 bytes | Primitive | A single UTF-16 code unit, such as `'A'` |
| `String` | Varies | Reference | A sequence of characters, such as `"Hello World"` |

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

| Method | Behavior |
| --- | --- |
| `sc.nextLine()` | Reads the rest of the current line and consumes the line separator. |
| `sc.nextInt()` | Reads the next token as an integer. |
| `sc.close()` | Closes the scanner and its input source. |

After `nextInt()`, the rest of the line, including the newline from pressing Enter, remains unread. If you want to read text from the next line with `nextLine()`, first call `sc.nextLine()` to consume that remainder. The example includes this step for practice, even though it does not read another line afterward.

Close the scanner when input is no longer needed. Closing a scanner connected to `System.in` also closes `System.in`.
