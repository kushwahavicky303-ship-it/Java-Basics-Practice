package oops.Inheritance;

public class Inheritance3 {
    public static void main(String args[]){
        System.out.println("Inheritance using constructor");
        Dog2 d2 = new Dog2();
        System.out.println(d2.name);
        d2.displeyName();
        d2.bark();


    }
}
class Animal2{
    String name;
    Animal2(){
        name = "Tiger";
    }
    void displeyName(){
        System.out.println("Name of Animal is" +name);
    }
}
class Dog2 extends Animal2{
    void bark(){
        System.out.println("Dog is barking");
    }
}

