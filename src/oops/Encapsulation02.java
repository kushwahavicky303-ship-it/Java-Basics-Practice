package oops;

public class Encapsulation02 {
    public static void main(String args[]){
        System.out.println("Encapsulation using validation");
        Employee1 e1 = new Employee1();
        e1.setSalary(500000);
        System.out.println("salary is: " +e1.getSalary());
        e1.setSalary(-2000);
        System.out.println("Salary is" +e1.getSalary());

    }
}
class Employee1{
    private int salary;
    public void setSalary(int s){
        if(s>0){
            salary = s;
        }
        else{
            System.out.println("Invalid Salary");
        }
    }
    public int getSalary(){
        return salary;
    }
}