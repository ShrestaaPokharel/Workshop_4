package workshop4;

final class FinalClass {
    void show() {
        System.out.println("This is final class");
    }
}

class Parent2 {
    final void display() {
        System.out.println("Final method");
    }
}

class Child2 extends Parent2 {
}

public class qno6 {
    public static void main(String[] args) {
        FinalClass f = new FinalClass();
        f.show();

        Child2 c = new Child2();
        c.display();
    }
}