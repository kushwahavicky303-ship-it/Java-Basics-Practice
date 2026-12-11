package oops.Inheritance;

public class Inheritance2 {
    public static void main(String args[]){
        System.out.println("welcome to the multilevel inheritance");
//        Animal a1 = new Animal();
//        a1.eat();
//        a1.bark(); //this method cannot called by Animals
//        a1.weeping();
        //Actual object
        Puppy p1 = new Puppy();
        p1.eat();
        p1.bark();
        p1.weeping();

    }
}
class Animal{
    void eat(){
        System.out.println("Animal is eating: ");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dogs are barking");
    }
}
class Puppy extends Dog{
    void weeping(){
        System.out.println("Puppy is weeping");
    }
}