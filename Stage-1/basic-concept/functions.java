abstract class Shape {
    abstract void draw();
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing Circle");
    }
}


public class functions {
// Predefined (Standard Library) Methods: Methods provided by Java libraries,
//  e.g., Math.random(), System.out.println().
// User-Defined Methods: Methods written by the programmer, customized for specific requirements.
// Static Methods: Belong to the class;
// can be called without creating an object. Declared with the static keyword.
// Instance Methods: Require an instance of the class to be called. Can access object data.
// Abstract Methods: Declared without a method body in abstract classes,
//  to be implemented by subclasses.

    void greet() {
        System.out.println("Hello from user-defined method!");
    }

    static int sum(int a, int b) {
        return a + b;
    }

    int age = 25;
    void printAge() {
        System.out.println("Age is " + age);
    }


    static int factorial(int n) {
        if (n <= 1)
            return 1;
        else
            return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        functions obj = new functions();
        obj.greet();

        int result = sum(5, 10);
        System.out.println("Sum is " + result);

        obj.printAge();


        Shape shape = new Circle();
        shape.draw();

        System.out.println("Factorial of 5: " + factorial(5));
    }
}
