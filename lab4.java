//introduction to java 
//question1
public class lab4 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}

//question2
import java.util.Scanner;

public class lab4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int sum = a + b;
        System.out.println("Sum = " + sum);
    }
}
//classes and object
//question1
class Student {
    String name;
    int roll;
    float marks;

    void display() {
        System.out.println("Name: " + name + ", Roll: " + roll + ", Marks: " + marks);
    }
}

public class lab4 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Sneha";
        s1.roll = 101;
        s1.marks = 89.5f;

        Student s2 = new Student();
        s2.name = "Rahul";
        s2.roll = 102;
        s2.marks = 76.2f;

        s1.display();
        s2.display();
    }
}
//question2
class BankAccount {
    private int accountNumber;
    private double balance;

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

public class lab4 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.setAccountNumber(12345);
        acc.setBalance(5000.75);

        System.out.println("Account No: " + acc.getAccountNumber());
        System.out.println("Balance: " + acc.getBalance());
    }
}
//question3
interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Square implements Drawable {
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

public class lab4 {
    public static void main(String[] args) {
        Drawable d1 = new Circle();
        Drawable d2 = new Square();

        d1.draw();
        d2.draw();
    }
}
//inheritance and polymorphisim
//question1
class Person {
    String name;
    int age;

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Employee extends Person {
    double salary;

    void display() {
        super.display();
        System.out.println("Salary: " + salary);
    }
}

public class lab4 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Sneha";
        emp.age = 22;
        emp.salary = 50000;

        emp.display();
    }
}
//question2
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

public class lab4 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Sum (int): " + calc.add(10, 20));
        System.out.println("Sum (double): " + calc.add(5.5, 3.2));
        System.out.println("Sum (3 ints): " + calc.add(1, 2, 3));
    }
}
//question3
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class lab4 {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();  // Dog barks
        a2.sound();  // Cat meows
    }
}
//abstract class and interface
//question1
abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    void area() {
        System.out.println("Area of Circle = " + (Math.PI * radius * radius));
    }
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l; width = w;
    }
    void area() {
        System.out.println("Area of Rectangle = " + (length * width));
    }
}

public class lab4 {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4, 6);

        s1.area();
        s2.area();
    }
}
//question2
interface Playable {
    void play();
}

class Cricket implements Playable {
    public void play() {
        System.out.println("Playing Cricket");
    }
}

class Football implements Playable {
    public void play() {
        System.out.println("Playing Football");
    }
}

public class lab4 {
    public static void main(String[] args) {
        Playable p1 = new Cricket();
        Playable p2 = new Football();

        p1.play();
        p2.play();
    }
}
//question3
interface A {
    void show();
}

interface B {
    void display();
}

class C implements A, B {
    public void show() {
        System.out.println("Show from Interface A");
    }
    public void display() {
        System.out.println("Display from Interface B");
    }
}

public class lab4 {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
        obj.display();
    }
}
//packages and access control
//question1
mathops/Operations.java
lab4.java
package mathops;

public class Operations {
    public int add(int a, int b) {
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }
}
import mathops.Operations;

public class lab4 {
    public static void main(String[] args) {
        Operations op = new Operations();
        System.out.println("Addition: " + op.add(10, 5));
        System.out.println("Subtraction: " + op.subtract(10, 5));
    }
}
//question 2
class AccessDemo {
    private int privateVar = 10;
    public int publicVar = 20;
    protected int protectedVar = 30;
    int defaultVar = 40; // package-private

    private void privateMethod() {
        System.out.println("Private Method");
    }
    public void publicMethod() {
        System.out.println("Public Method");
    }
    protected void protectedMethod() {
        System.out.println("Protected Method");
    }
    void defaultMethod() {
        System.out.println("Default Method");
    }
}

public class lab4 {
    public static void main(String[] args) {
        AccessDemo obj = new AccessDemo();

        // System.out.println(obj.privateVar); ❌ not accessible
        System.out.println(obj.publicVar);    // ✅
        System.out.println(obj.protectedVar); // ✅ same package
        System.out.println(obj.defaultVar);   // ✅ same package

        obj.publicMethod();
        obj.protectedMethod();
        obj.defaultMethod();
        // obj.privateMethod(); ❌ not accessible
    }
}
//exception handling
//question1
import java.util.Scanner;

public class lab4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        try {
            int result = a / b;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero!");
        }
    }
}
//question2
public class lab4 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};

        try {
            System.out.println(arr[5]); // invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        }
    }
}
//question3
public class lab4 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};

        try {
            System.out.println(arr[5]); // invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        }
    }
}









