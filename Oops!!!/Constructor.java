1. What is a Constructor?
A constructor is a special block in Java used to initialize an object when it is created.

Important characteristics:
- Constructor name must be the same as the class name.
- It has no return type, not even void.
- It is automatically called when an object is created.
- Constructors can be overloaded.
- Constructors cannot be inherited or overridden.
2. Types of Constructors
Java constructors are commonly classified into:

A. Default Constructor

If you don't write any constructor, the Java compiler provides a default constructor.
class Student {
    int age;
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.age);
    }
}

Output:
0

B. No-Argument Constructor

A constructor explicitly written without parameters.
class Student {
    Student() {
        System.out.println("Constructor called");
    }
}

C. Parameterized Constructor

A constructor that accepts parameters to initialize object properties.
class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

3. Constructor Overloading
Having multiple constructors in the same class with different parameter lists is called constructor overloading.
class Student {

    String name;
    int age;

    Student() {
        name = "Unknown";
        age = 0;
    }

    Student(String n) {
        name = n;
    }

    Student(String n, int a) {
        name = n;
        age = a;
    }
}

4. The this Keyword
this refers to the current object.

It is commonly used to differentiate instance variables from constructor parameters.
class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

Here:
- this.name → Instance variable.
- name → Constructor parameter.
5. Constructor vs Method
Constructor	Method
Initializes objects	Performs operations
Same name as class	Can have any valid name
No return type	Has a return type or void
Called during object creation	Called explicitly or through other code
Cannot be overridden	Can be overridden
6. Important Interview Questions
1. What is a constructor?
2. What is a default constructor?
3. Default constructor vs no-argument constructor?
4. What is constructor overloading?
5. Can a constructor be private?
6. Can a constructor be static?
7. Can constructors be inherited?
8. What is the use of this keyword?
9. Can a constructor call another constructor?
7. Coding Practice
Create a BankAccount class.

Requirements:
- Account holder name.
- Account number.
- Balance.
- Create a no-argument constructor.
- Create a parameterized constructor.
- Create a method to display account details.
- Create three objects using different constructors.