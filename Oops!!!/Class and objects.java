1. What is a Class?
A class is a blueprint or template used to create objects. It contains variables (fields) and methods (behaviour).
2. What is an Object?
An object is an instance of a class. It has state and behaviour.
Class	Object
Blueprint	Instance of a class
Logical definition	Runtime entity
Defines properties and behaviour	Has actual values and uses behaviour
3. Java example=
class Student {

    String name;
    int age;

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Harshal";
        s1.age = 20;

        s1.display();
    }
}

4. How object creation works
Student s1 = new Student();

- Student → Reference type.
- s1 → Reference variable.
- new → Allocates memory for the object.
- Student() → Constructor call.
The reference variable stores a reference to the object, not the object itself.
5. Important concepts!!!
- A class can create multiple objects.
- Each object has its own instance variables.
- Objects can call methods defined in their class.
- Static members belong to the class rather than individual objects.
6. Interview questions!!!
1. What is a class?
2. What is an object?
3. What is the difference between a class and an object?
4. What happens when we use the new keyword?
5. Can we create multiple objects from one class?
6. What is the difference between instance and static variables?
7. Coding practice!!!
Create a BankAccount class with:
- Account holder name
- Account number
- Balance
- deposit() method
- withdraw() method
- displayBalance() method
Create two objects and perform different transactions.