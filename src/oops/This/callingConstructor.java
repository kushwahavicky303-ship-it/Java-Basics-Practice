package oops.This;

public class callingConstructor {
    public static void main(String args[]){
        System.out.println("calling constructor of the same class");
        Employee e1 = new Employee();

    }
}
class Employee {
    Employee() {
        this(50000);
        System.out.println("Default constructor");
    }
    Employee(int salary) {
        System.out.println("Salary: " + salary);
    }
}