package oops.Super;

public class AccessConstructor {
    public static void main(String args[]){
        System.out.println("calling parent class constructors: ");
        Child2 obj2 = new Child2();
    }
}
class Parent2{
    Parent2(){
        System.out.println(" parent method constructor");
    }
}
class Child2 extends Parent2{
    Child2(){
        super();
        System.out.println("child method constructor");
    }
}

