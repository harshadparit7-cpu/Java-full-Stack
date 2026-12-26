1. What is Abstraction? >>>
Abstraction means hiding implementation details and showing only essential features to the user.

Example: When you drive a car:
- You use the steering wheel, accelerator and brakes.
- You don't need to know how the engine works internally.
Java achieves abstraction using:
1. Abstract classes
2. Interfaces
2. Abstract Class >>>
An abstract class is a class declared using the abstract keyword.
- It cannot be instantiated directly.
- It can contain abstract and non-abstract methods.
- It can have constructors and variables.
- A child class must implement its inherited abstract methods unless the child is also abstract.
Example >>>
abstract class Animal {

    abstract void sound(); // Abstract method

    void eat() {           // Concrete method
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Main {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();
        d.eat();
    }
}

Output:
Dog barks
Animal eats

Important Points >>>
- Abstract method has no body.
- Concrete method has a body.
- Abstract classes can have constructors.
- Abstract classes can have static methods.
- We cannot create an object directly from an abstract class.
3. Interface >>>
An interface is a blueprint that defines a contract that implementing classes must follow.

We use the interface keyword to create an interface and implements to use it in a class.
Example >>>
interface Vehicle {

    void start();
}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car starts");
    }
}

public class Main {
    public static void main(String[] args) {

        Car c = new Car();
        c.start();
    }
}

Output:
Car starts

Important Points >>>
- Interfaces cannot be instantiated directly.
- A class uses implements to implement an interface.
- Interface abstract methods are implicitly public abstract.
- Variables declared in an interface are implicitly public static final.
- A class can implement multiple interfaces.
- Interfaces can have default, static and private methods (with method bodies).
4. Abstract Class vs Interface >>>
Abstract Class	Interface
Uses abstract class	Uses interface
Extended using extends	Implemented using implements
Can have constructors	Cannot have constructors
Can have instance variables	Fields are public static final
Can have abstract and concrete methods	Can have abstract, default, static and private methods
A class can extend only one class	A class can implement multiple interfaces
5. Real-World Example >>>
Think about a payment system.

Different payment methods follow the same contract but implement payment differently.
interface Payment {
    void pay();
}

class Upi implements Payment {

    public void pay() {
        System.out.println("Payment through UPI");
    }
}

class Card implements Payment {

    public void pay() {
        System.out.println("Payment through Card");
    }
}

Both classes follow the Payment interface but have different implementations.
6. Interview Questions >>>
1. What is abstraction in Java?
2. How can we achieve abstraction in Java?
3. What is an abstract class?
4. Can we create an object of an abstract class?
5. Can an abstract class have a constructor?
6. Can an abstract class have concrete methods?
7. What is an interface?
8. Can an interface have a constructor?
9. Can a class implement multiple interfaces?
10. Difference between abstract class and interface?
11. Can an abstract class implement an interface?
12. Can an interface extend another interface?
7. Coding Practice >>>
Create an abstract class Bank:
- Add an abstract method getInterestRate().
- Create two child classes: SBI and HDFC.
- Return different interest rates from both classes.
- Display the interest rates.