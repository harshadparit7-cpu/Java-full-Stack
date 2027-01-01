# Java ArrayList

An `ArrayList` is a list that can grow and shrink while the program runs. A normal array has a fixed size, so you must know how many items you need. With an `ArrayList`, you don't.

It belongs to the `java.util` package, so import it first:

```java
import java.util.ArrayList;
```

## 1. Declare
Declaring tells Java the name of the variable and the type of values it will hold. No list exists yet, so you can't add anything.
```java
ArrayList<Integer> numbers;
```

## 2. Initialize
`new ArrayList<>()` creates the actual list. It starts empty, with size 0. You can declare and initialize in one line.
```java
ArrayList<Integer> numbers = new ArrayList<>();
```

## 3. Add: `add(value)`
Puts a value at the end of the list. The list grows on its own.
```java
numbers.add(5);   // [5]
numbers.add(10);  // [5, 10]
```

## 4. Access: `get(index)`
Reads a value by its position (index). Counting starts at 0, so the last index is `size() - 1`.
```java
int first = numbers.get(0);                      // 5
int last = numbers.get(numbers.size() - 1);      // 10
```

## 5. Update: `set(index, value)`
Replaces the old value at that position. The size stays the same.
```java
numbers.set(1, 99);  // [5, 99]
```

## 6. Size: `size()`
Tells how many elements are in the list right now. It changes when you add or remove items.
```java
int n = numbers.size();  // 2
```

## 7. Loop
A `for` loop visits every element one by one. `i` is the index: it starts at 0 and stops before `size()`.
```java
for (int i = 0; i < numbers.size(); i++) {
    System.out.println(numbers.get(i));
}
```

## 8. Take input
`Scanner` reads what the user types. Each number is added to the list as soon as it is read.
```java
Scanner sc = new Scanner(System.in);   // needs import java.util.Scanner;
for (int i = 0; i < 5; i++) {
    numbers.add(sc.nextInt());         // adds 5 numbers
}
```

## Remember
- Use `Integer`, not `int`, inside `< >`. An `ArrayList` stores objects, and `int` is a primitive type.
- `get()` or `set()` with an invalid index throws `IndexOutOfBoundsException`.
- `set()` does not add a new element. Use `add()` for that.
- Loop condition is `i < size()`, not `i <= size()`.
- Arrays use `length`, ArrayList uses `size()`.

## Interview Questions

1. Array vs ArrayList?
2. Why can't we write `ArrayList<int>`?
3. How does an ArrayList grow?
4. What is the time complexity?
5. `remove(1)` vs `remove(Integer.valueOf(1))`?
6. Is ArrayList thread-safe?
7. ArrayList vs LinkedList?

## Interview Answers

**1. Array vs ArrayList?**
An array has a fixed size and can hold primitives or objects. An `ArrayList` grows and shrinks, and holds only objects.

**2. Why can't we write `ArrayList<int>`?**
Generics work only with object types. Use the wrapper class `Integer`. Java converts `int` to `Integer` automatically (autoboxing).

**3. How does an ArrayList grow?**
It uses an array inside. When that array is full, Java creates a bigger one (about 1.5 times in OpenJDK) and copies the elements.

**4. What is the time complexity?**
`get` and `set`: O(1). Adding at the end: O(1) on average. Inserting or removing in the middle: O(n), because elements shift.

**5. `remove(1)` vs `remove(Integer.valueOf(1))`?**
In an `ArrayList<Integer>`, `remove(1)` removes the element at index 1. `remove(Integer.valueOf(1))` removes the first element equal to 1.

**6. Is ArrayList thread-safe?**
No. If many threads change it, you need synchronization or a class such as `CopyOnWriteArrayList`.

**7. ArrayList vs LinkedList?**
`ArrayList` is faster for access by index. `LinkedList` can add or remove at the front quickly.

## Coding Problems

Solve all of them before looking at the answers. In all of them, `list` is an `ArrayList<Integer>`.

### 1. Sum and average
`[10, 20, 30]` gives sum `60`, average `20.0`. The list is not empty.

### 2. Largest element
`[4, 9, 2]` gives `9`. The list is not empty.

### 3. Double the even numbers
`[1, 2, 3, 4]` becomes `[1, 4, 3, 8]`.

### 4. Reverse without a second list
`[1, 2, 3]` becomes `[3, 2, 1]`.

### 5. Second largest
`[5, 9, 9, 7]` gives `7`. There are at least two different values.

## Coding Answers

### 1. Sum and average
```java
int sum = 0;
for (int i = 0; i < list.size(); i++) {
    sum += list.get(i);
}
double avg = (double) sum / list.size();
```

### 2. Largest element
```java
int max = list.get(0);
for (int i = 1; i < list.size(); i++) {
    if (list.get(i) > max) max = list.get(i);
}
```

### 3. Double the even numbers
```java
for (int i = 0; i < list.size(); i++) {
    if (list.get(i) % 2 == 0) list.set(i, list.get(i) * 2);
}
```

### 4. Reverse without a second list
```java
int n = list.size();
for (int i = 0; i < n / 2; i++) {
    int temp = list.get(i);
    list.set(i, list.get(n - 1 - i));
    list.set(n - 1 - i, temp);
}
```

### 5. Second largest
```java
int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
for (int x : list) {   // for-each loop: visits every element
    if (x > first) {
        second = first;
        first = x;
    } else if (x > second && x < first) {
        second = x;
    }
}
```