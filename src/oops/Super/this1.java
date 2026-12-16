package oops.Super;

public class this1 {
    public static void main(String args[]){
        System.out.println("this.age refers to the current object");
        Employee e1 = new Employee();
        e1.setSalary(50000);
        e1.display();
    }
}
class Employee{
    int salary;
    void setSalary(int salary){
        this.salary = salary;
    }
    void display(){
        System.out.println("Employee salary: "+salary);
    }

}
