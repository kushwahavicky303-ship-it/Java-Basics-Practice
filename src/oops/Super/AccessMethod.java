package oops.Super;

public class AccessMethod {
    public static void main(String args[]){
        Child1 obj1 = new Child1();
        obj1.display();

    }
}
class Parent1{
    void show(){
        System.out.println("parent method");
    }
}
class Child1 extends Parent1{
    void show(){
        System.out.println("child method");
    }
    void display(){
        show();
        super.show();
    }
}