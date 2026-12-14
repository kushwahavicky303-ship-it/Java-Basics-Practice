package oops.Inheritance;

public class multilevelInheritance {
    public static void main(String args[]){
        System.out.println("Multi-level Inheritance:");
        EngineeringStudent1 e1 = new EngineeringStudent1();
        e1.name = "Jenny";
        e1.rollNumber = 332432;
        e1.branch = "CSE";
        System.out.println("Name: " +e1.name);
        System.out.println("rollNumber: " +e1.rollNumber);
        System.out.println("Branch: " +e1.branch);
        e1.displayPerson();
        e1.displayStudent();
        e1.displayEngineeringStudent();
    }
}
class Person1 {
    String name;
    void displayPerson(){
        System.out.println("persons are displaying: ");
    }
}
class Student1 extends Person1{
    int rollNumber;
    void displayStudent(){
        System.out.println("Student's rollNumber is displaying");
    }
}
class EngineeringStudent1 extends Student1{
    String branch;
    void displayEngineeringStudent(){
        System.out.println("Engineering student is displaying");
    }
}