package workshop4;

class Parent {
    private int a = 10;
    protected int b = 20;
    public int c = 30;
}

class Child extends Parent {
    void show() {
        // System.out.println(a); ❌ not allowed
        System.out.println("Protected: " + b);
        System.out.println("Public: " + c);
    }
}

public class qno5 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }
}