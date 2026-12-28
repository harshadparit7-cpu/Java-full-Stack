# Common Bug Patterns in Java

## 1. What are Common Bug Patterns?

Common bug patterns are frequently occurring programming mistakes that can cause compilation errors, run-time errors, or logical errors.

Identifying these patterns helps programmers debug code effectively.

**Important practices:**
- Keep code organized using comments.
- Read and understand error messages.
- Check variable values and conditions.
- Test code with different inputs.

## 2. Common Bug Patterns

### A. Off-by-One Errors

An off-by-one error occurs when a loop or index uses an incorrect boundary, causing it to access an invalid position.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        String text = "ABCD";

        for (int i = 0; i < text.length(); i++) {
            System.out.println(text.charAt(i + 1));
        }
    }
}
```

**Problem:** The last iteration tries to access index 4, which doesn't exist.

**Error:** StringIndexOutOfBoundsException.

**Correction:**

```java
for (int i = 0; i < text.length(); i++) {
    System.out.println(text.charAt(i));
}
```

### B. Using the Wrong Data Type

Using incompatible data types can cause compilation errors or unexpected results.

**Example 1: String concatenation**

```java
String age = "25";
System.out.println(age + 5);
```

**Output:** 255

**Reason:** Java concatenates the String and integer instead of performing addition.

**Example 2: Incompatible data types**

```java
String age = "25";
int result = age + 5;
```

**Error:** Compilation error because a String cannot be assigned to an int.

**Correction:**

```java
String age = "25";
int result = Integer.parseInt(age) + 5;

System.out.println(result);
```

**Output:** 30

### C. Mismatched Parentheses

Missing or misplaced parentheses can cause compilation errors.

**Incorrect code:**

```java
System.out.println("Hello"
```

**Error:** ')' expected.

**Correct code:**

```java
System.out.println("Hello");
```

### D. Infinite Loops

An infinite loop occurs when a loop condition remains true and the loop never terminates.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        int x = 5;

        while (x > 0) {
            System.out.println(x);
        }
    }
}
```

**Problem:** The variable `x` is never updated, so the condition remains true.

**Correction:**

```java
int x = 5;

while (x > 0) {
    System.out.println(x);
    x--;
}
```

### E. Index Errors

An index error occurs when we try to access a position outside the valid range of a String or array.

**Example:**

```java
public class Main {
    public static void main(String[] args) {

        String text = "123";

        System.out.println(text.charAt(5));
    }
}
```

**Error:** StringIndexOutOfBoundsException.

**Reason:** The String has indexes from 0 to 2. Index 5 does not exist.

**Correction:**

```java
System.out.println(text.charAt(2));
```

## 3. Important Points to Remember

1. Off-by-one errors occur due to incorrect index boundaries.
2. Wrong data types can cause compilation errors or unexpected output.
3. Mismatched parentheses cause compilation errors.
4. Infinite loops occur when termination conditions are never reached.
5. Index errors occur when accessing invalid positions.
6. Error messages help identify the source of bugs.

## 4. Interview Questions

1. What is an off-by-one error?
2. What is an infinite loop?
3. Why does String + int produce concatenation?
4. What happens when incompatible data types are assigned?
5. What is a StringIndexOutOfBoundsException?
6. How can you prevent index errors?
7. How do you identify an infinite loop?
8. Why are comments useful while debugging?

## 5. My Mistakes

- [ ]
- [ ]
- [ ]

## 6. Revision Tracking

- [ ] Day 1 – Understand the concepts.
- [ ] Day 3 – Recall without notes.
- [ ] Day 7 – Practise identifying bugs.
- [ ] Day 15 – Interview questions.
- [ ] Day 30 – Final revision.