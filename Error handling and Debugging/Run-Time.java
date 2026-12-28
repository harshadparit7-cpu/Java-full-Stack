# Run-time Errors in Java

## 1. What are Run-time Errors?

Run-time errors are errors that occur while a program is executing.

The program compiles successfully and starts running, but something unexpected happens that prevents it from completing successfully.

**Common reasons:**
- Unexpected user input.
- Dividing an integer by zero.
- Accessing an invalid String index.

## 2. Identifying Run-time Errors

### A. Input Operations

When using the `Scanner` class, entering unexpected data can cause a run-time error.

**Example:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();

        System.out.println("Age is " + age);

        scanner.close();
    }
}
```

**Problem:** If the user enters text instead of an integer, the program throws an `InputMismatchException`.

### B. Integer and Float Operations

Dividing an integer by zero causes a run-time error.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        int result = 10 / 0;

        System.out.println(result);
    }
}
```

**Error:** `ArithmeticException`

**Reason:** Integer division by zero is not allowed in Java.

**Important:** Floating-point division by zero behaves differently in Java. It produces `Infinity`, `-Infinity`, or `NaN` rather than throwing an `ArithmeticException`.

### C. String Methods

Accessing an index outside the valid String range causes a run-time error.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        String string = "hello";

        char character = string.charAt(10);

        System.out.println(character);
    }
}
```

**Error:** `StringIndexOutOfBoundsException`

**Reason:** The String `"hello"` has indexes from 0 to 4. Index 10 does not exist.

## 3. Important Points to Remember

1. Run-time errors occur during program execution.
2. The program can compile successfully but still crash.
3. Unexpected input can cause `InputMismatchException`.
4. Integer division by zero causes `ArithmeticException`.
5. Accessing an invalid String index causes `StringIndexOutOfBoundsException`.

## 4. Interview Questions

1. What is a run-time error?
2. When do run-time errors occur?
3. Can a program compile successfully but crash during execution?
4. What happens when we divide an integer by zero?
5. What is `InputMismatchException`?
6. What happens when we access an invalid String index?
7. What is the difference between integer and floating-point division by zero?

