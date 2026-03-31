package workshop4;

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(double a, double b, double c) {
        return a + b + c;
    }
}

public class qno7 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("2 int: " + c.add(5, 8));
        System.out.println("3 int: " + c.add(10, 15, 20));
        System.out.println("2 double: " + c.add(3.5, 2.7));
        System.out.println("3 double: " + c.add(1.1, 2.2, 3.3));
    }
}