package oops.Inheritance;

public class SingleInheritance {
    public static void main(String args[]){
        System.out.println("Single inheritance:");
        Student s1 = new Student();
        s1.name = "John";
        s1.age = 22;
        s1.rollNumber = 2301;
        System.out.println("Name: " +s1.name);
        System.out.println("Age: " +s1.age);
        System.out.println("rollNumber: " +s1.rollNumber);
        s1.displayPerson();
        s1.displayStudent();

    }
}
class Person{
    String name;
    int age;
    void displayPerson(){
        System.out.println("persons are displaying: ");
    }
}
class Student extends Person{
    int rollNumber;
    void displayStudent(){
        System.out.println("Student are displaying");
    }
}