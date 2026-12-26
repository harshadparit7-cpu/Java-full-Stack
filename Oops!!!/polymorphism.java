1. What is Polymorphism? >>>
Polymorphism means one name with many forms.

In Java, the same method can behave differently depending on the parameters or the object.

Example: A person can behave differently in different situations. Similarly, a Java method can perform different actions.

There are two types of polymorphism:
1. Compile-time polymorphism (Method Overloading)
2. Runtime polymorphism (Method Overriding)
2. Compile-Time Polymorphism (Method Overloading) >>>
When multiple methods have the same name but different parameters, it is called method overloading.
Example >>>
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Main {
    public static void main(String[] args) {

        Calculator obj = new Calculator();

        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10.5, 20.5));
        System.out.println(obj.add(10, 20, 30));
    }
}

Output:
30
31.0
60

Java decides which method to call based on the arguments passed.
Rules of Method Overloading >>>
- Method names must be the same.
- Parameters must be different in number, type, or order.
- Changing only the return type is not enough.
- Methods can be overloaded in the same class.
3. Runtime Polymorphism (Method Overriding) >>>
When a child class provides its own implementation of a method already defined in the parent class, it is called method overriding.
Example >>>
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal a;

        a = new Dog();
        a.sound();

        a = new Cat();
        a.sound();
    }
}

Output:
Dog barks
Cat meows

Important Concept >>>
Animal a = new Dog();
a.sound();

- Animal → Parent class
- a → Parent reference variable
- new Dog() → Child object
- sound() → Calls the Dog class method
The method that executes depends on the actual object, not the reference type.

This is called Dynamic Method Dispatch.
4. Method Overloading vs Method Overriding >>>
Method Overloading	Method Overriding
Same method name	Same method signature
Different parameters	Same parameters
Usually in the same class	Requires inheritance
Compile-time polymorphism	Runtime polymorphism
Inheritance not required	Inheritance required
5. Important Interview Rules >>>
Question	Answer
Can we overload a method by changing only its return type?	No
Can we override a static method?	No, static methods are hidden, not overridden.
Can we override a private method?	No
Can we override a final method?	No
Can we overload a static method?	Yes
Can a parent reference hold a child object?	Yes
Which method executes in runtime polymorphism?	The overridden method of the actual object.
6. Interview Questions >>>
1. What is polymorphism in Java?
2. What are the two types of polymorphism?
3. What is method overloading?
4. What is method overriding?
5. Difference between overloading and overriding?
6. Why is method overloading called compile-time polymorphism?
7. Why is method overriding called runtime polymorphism?
8. What is dynamic method dispatch?
9. Can we override static, private, and final methods?
10. Can we achieve runtime polymorphism without inheritance?
7. Coding Practice >>>
Task 1: Method Overloading

Create a Calculator class with three multiply() methods:
- Multiply two integers.
- Multiply three integers.
- Multiply two double values.
Task 2: Method Overriding

Create:
- Parent class: Vehicle
- Child class: Car
- Child class: Bike
Create a method called start() in the parent class. Override it in both child classes.

Call the methods using a parent-class reference.