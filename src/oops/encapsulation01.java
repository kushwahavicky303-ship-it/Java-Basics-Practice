package oops;

public class encapsulation01 {
    public static void main(String args[]){
        System.out.println("welcome to encapsulation opps");
        Student1 s1 = new Student1();
        s1.setName("Aditya");
        System.out.println("Name is: " +s1.getName());

    }
}
class Student1{
    private String name;
    public void setName(String n){
        name = n;
    }
    public String getName(){
        return name;
    }
}