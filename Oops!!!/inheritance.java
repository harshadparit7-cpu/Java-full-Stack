What is Inheritance?
Inheritance is an OOP concept in which one class acquires the properties and methods of another class.

It helps achieve code reusability.
- Parent class → Superclass
- Child class → Subclass
- Keyword → extends
2. Basic Syntax
class Parent {
    // Properties and methods
}

class Child extends Parent {
    // Additional properties and methods
}

3. Example
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();  // Parent method
        d.bark(); // Child method
    }
}

Output:
Animal is eating
Dog is barking

Here, Dog inherits the eat() method from Animal.
4. Types of Inheritance
Java supports these inheritance types through classes:
Type	Meaning	Supported?
Single	One parent → One child	Yes
Multilevel	Grandparent → Parent → Child	Yes
Hierarchical	One parent → Multiple children	Yes
Multiple	One child → Multiple parents	No, through classes
Java supports multiple inheritance of type through interfaces.
A. Single Inheritance
Animal
   |
   Dog

B. Multilevel Inheritance
Animal
   |
   Dog
   |
   Puppy

C. Hierarchical Inheritance
       Animal
       /    \
     Dog    Cat

D. Multiple Inheritance
 Parent1    Parent2
      \      /
       Child

Java doesn't support multiple inheritance through classes because it can create ambiguity, such as the diamond problem.
5. The super Keyword
super refers to the immediate parent class.

Uses:
1. Access parent class variables.
2. Call parent class methods.
3. Call parent class constructors.
Example:
class Animal {

    String name = "Animal";

    void display() {
        System.out.println("Parent method");
    }
}

class Dog extends Animal {

    String name = "Dog";

    void show() {
        System.out.println(super.name);
        super.display();
    }
}

Output:
Animal
Parent method

6. Constructor in Inheritance
When a child object is created, the parent constructor executes before the child constructor.
class Parent {

    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child constructor");
    }
}

Output:
Parent constructor
Child constructor

Important: Java inserts an implicit super() call if you don't explicitly call a parent constructor. This works only when the parent has an accessible no-argument constructor.
7. Advantages of Inheritance
- Code reusability.
- Reduces code duplication.
- Supports method overriding.
- Helps create hierarchical relationships.
8. Important Interview Questions
1. What is inheritance?
2. Why do we use inheritance?
3. What is the difference between superclass and subclass?
4. What are the types of inheritance?
5. Why doesn't Java support multiple inheritance through classes?
6. What is the use of super?
7. Difference between this and super?
8. Are constructors inherited?
9. Can private members be inherited?
10. What is the order of constructor execution?
9. Coding Practice
Create these classes:
- Vehicle – brand, speed and start() method.
- Car – fuelType and drive() method.
- ElectricCar – batteryCapacity and charge() method.
Use multilevel inheritance.

Create an ElectricCar object and access the methods inherited from both parent classes.