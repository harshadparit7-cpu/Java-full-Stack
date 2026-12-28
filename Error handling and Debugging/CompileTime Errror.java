# Compilation Errors in Java

## 1. What are Compilation Errors?

Compilation errors occur when Java code contains mistakes that prevent the compiler from successfully compiling the program.

**Compilation:**
The process of translating Java source code into bytecode before execution.

If the compiler finds mistakes, it reports compilation errors.

## 2. Common Types of Compilation Errors

### A. Misspelled Keywords

Java is case-sensitive.

Examples:
- `Public` ❌ → `public` ✅
- `Main` ❌ → `main` ✅
- `system` ❌ → `System` ✅

**Incorrect code:**

```java
Public static void Main(String args) {
    system.out.println("Hello, World!");
}
```

**Correct code:**

```java
public static void main(String[] args) {
    System.out.println("Hello, World!");
}
```

### B. Missing or Extra Punctuation

Java requires proper punctuation and syntax.

Common mistakes:
- Missing semicolon `;`
- Missing closing parenthesis `)`
- Missing closing braces `}`
- Extra punctuation.

**Incorrect code:**

```java
System.out.println("Hello, World!";
```

**Correct code:**

```java
System.out.println("Hello, World!");
```

### C. Incorrect Indentation

Java does not use indentation to define code blocks.

Java uses curly braces `{}` to define code blocks.

Therefore:
- Incorrect indentation does not cause a compilation error by itself.
- Proper indentation improves readability.
- Missing or misplaced braces can cause compilation errors.

**Example:**

```java
public class Main {
public static void main(String[] args) {
if (true) {
System.out.println("Hello Java");
}
}
}
```

This code can compile successfully despite poor indentation.

## 3. Important Points to Remember

1. Java is case-sensitive.
2. Keywords must be written correctly.
3. Statements generally end with semicolons.
4. Parentheses and braces must be properly matched.
5. Indentation is not compulsory for compilation.
6. Compilation happens before program execution.

## 4. Interview Questions

1. What is a compilation error?
2. When does compilation happen?
3. Is Java case-sensitive?
4. Does incorrect indentation cause compilation errors?
5. What happens if a semicolon is missing?
6. What is the difference between source code and bytecode?

## 5. My Mistakes

- [ ]
- [ ]
- [ ]

## 6. Revision Tracking

- [ ] Day 1 – Understand the concepts.
- [ ] Day 3 – Recall without notes.
- [ ] Day 7 – Practise identifying errors.
- [ ] Day 15 – Interview questions.
- [ ] Day 30 – Final revision.