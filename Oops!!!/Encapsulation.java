## 7. Interview Questions and Answers >>>

### Q1. What is encapsulation in Java?

Encapsulation is the process of wrapping data (variables) and methods into a single unit (class) and restricting direct access to the data.

### Q2. How do we achieve encapsulation in Java?

We achieve encapsulation by:
1. Declaring variables as private.
2. Providing public getter and setter methods.
3. Applying validation before modifying data when required.

### Q3. Why do we declare variables as private?

We declare variables as private to prevent direct access from outside the class and protect data from unwanted modifications.

### Q4. What are getters and setters?

- Getter: A method used to read the value of a private variable.
- Setter: A method used to modify the value of a private variable.

### Q5. What is the difference between encapsulation and data hiding?

- Encapsulation means wrapping data and methods together in a class.
- Data hiding means restricting direct access to data using access modifiers such as private.

### Q6. What are the advantages of encapsulation?

1. Data protection.
2. Controlled access.
3. Data validation.
4. Better code maintainability.
5. Flexibility to change internal implementation.

### Q7. Can we achieve encapsulation without getters and setters?

Yes. We can achieve encapsulation using private variables and controlled public methods.

Getters and setters are common techniques, but they are not compulsory.

### Q8. Is encapsulation the same as abstraction?

No.

- Encapsulation focuses on wrapping data and methods together and controlling access.
- Abstraction focuses on hiding implementation details and showing only essential features.

### Q9. Can we access private variables outside the class?

No, private variables cannot be accessed directly outside their class.

However, we can access or modify them indirectly through accessible methods.

### Q10. Can we apply validation inside setter methods?

Yes. We can apply validation inside setter methods to prevent invalid data.

Example:

```java
public void setAge(int age) {
    if (age > 0) {
        this.age = age;
    } else {
        System.out.println("Invalid age");
    }
}
```

### Q11. Does encapsulation provide complete security?

No. Encapsulation provides controlled access to data, but it does not guarantee complete application security.

### Q12. What is the main purpose of encapsulation?

The main purpose is to protect data from direct access and provide controlled access through methods.