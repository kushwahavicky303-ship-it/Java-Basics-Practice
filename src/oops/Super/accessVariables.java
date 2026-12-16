package oops.Super;

public class accessVariables {
    public static void main(String args[]){
        Child obj = new Child();
        obj.display();
    }
}
class Parent{
    int number = 10;

}
class Child extends Parent{
    int number = 20;
    void display(){
        System.out.println("child class variable: " +number);
        System.out.println("parent class variabl: " +super.number);
    }
}