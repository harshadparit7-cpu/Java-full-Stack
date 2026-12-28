# Logical Errors in Java

## 1. What are Logical Errors?

Logical errors occur when a program runs without crashing but produces incorrect results or behaves unexpectedly.

These errors are difficult to identify because the program doesn't show syntax errors or error messages.

**Common reasons:**
- Incorrect calculations.
- Wrong conditions.
- Incorrect assumptions about data.
- Mistakes in program logic.

## 2. Identifying Logical Errors

 A. Incorrect Calculation

Using the wrong mathematical operator can produce an incorrect result.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        int num1 = 5;
        int num2 = 10;

        // Logical error: subtraction instead of addition
        int result = num1 - num2;

        System.out.println(result);
    }
}
```

**Expected output:** 15

**Actual output:** -5

**Reason:** Used subtraction (`-`) instead of addition (`+`).

**Correction:**

```java
int result = num1 + num2;
```

### B. Incorrect Function Logic

Incorrect conditions can produce unexpected results.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        int number = -10;

        // Logical error
        if (number <= 0) {
            System.out.println("Number is positive");
        }
    }
}
```

**Actual output:** Number is positive

**Reason:** The condition `number <= 0` checks whether the number is zero or negative, not positive.

**Correction:**

```java
if (number > 0) {
    System.out.println("Number is positive");
}
```

## 3. How to Identify Logical Errors

1. Check the expected output.
2. Compare it with the actual output.
3. Verify mathematical calculations.
4. Check conditional statements.
5. Use print statements to inspect variable values.

## 4. Important Points to Remember

1. Logical errors don't necessarily crash the program.
2. The program compiles and executes successfully.
3. Output is incorrect or unexpected.
4. No error message necessarily identifies the problem.
5. Print statements can help identify logical errors.

## 5. Interview Questions

1. What is a logical error?
2. Why are logical errors difficult to identify?
3. Can a program execute successfully but produce incorrect output?
4. Give