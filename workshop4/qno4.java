package workshop4;

class Person {
    protected String address = "Biratnagar";
}
class Employee extends Person {
    String department = "IT";
    void show() {
        System.out.println("Address: " + address);
        System.out.println("Department: " + department);
    }
}
public class qno4 {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.show();   
     }
}
