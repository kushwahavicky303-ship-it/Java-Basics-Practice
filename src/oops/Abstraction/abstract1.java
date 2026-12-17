package oops.Abstraction;

public class abstract1 {
    public static void main(String args[]){
        System.out.println("Absraction is solving:");
        Dog d = new Dog();
        d.sound();
        d.eat();
//        Animal a = new Animal();
//        a.eat(); cannot be create object of abstract class
//        a.sound();

    }
}
abstract class Animal{
    abstract void sound();

    void eat(){
        System.out.println("Animal is eating:");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dogs are barking:");
    }
}
