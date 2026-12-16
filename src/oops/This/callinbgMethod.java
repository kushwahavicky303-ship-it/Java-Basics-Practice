package oops.This;

public class callinbgMethod {
    public static void main(String args[]){
        System.out.println("calling current method using this keyword");
        Student s1 = new Student();
        s1.display();
    }
}
class Student{
    void study(){
        System.out.println("Student is studying");
    }
    void display(){
        this.study();
    }
}
//this.study() current object ka study() method call karta hai.
