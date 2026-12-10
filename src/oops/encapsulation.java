package oops;

public class encapsulation {
    public static void main(String args[]){
        System.out.println("welcome to the encapsulation: ");
        Employee e = new Employee();
        e.setSalary(550000);
        System.out.println("the salary of employee: " +e.getSalary());

    }
}
class Employee{
    private int salary = 50000;
    public void setSalary(int s){
        salary = s;
    }
    public int getSalary(){
        return salary;
    }

}