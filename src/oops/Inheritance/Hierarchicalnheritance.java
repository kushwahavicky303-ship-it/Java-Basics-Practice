package oops.Inheritance;

public class Hierarchicalnheritance {
    public static void main(String args[]){
        System.out.println("Hierarchical Inheritance");
        Dog1 d1 = new Dog1();
        Cat1 c1 = new Cat1();
        d1.name = "Jimmy";
        c1.name = "chinki";
        System.out.println("Dog Name: " +d1.name);
        System.out.println("Cat Name: " +c1.name);
        d1.bark();
        c1.meow();
        d1.displayAnimal();
        c1.displayAnimal();
//        Animal1 a1 = new Animal1();
//        a1.name = "jimmy";
//    a1.displayAnimal();it can call only its own method
    }
}
class Animal1{
    String name;
    void displayAnimal(){
        System.out.println("Animal are running");
    }
}
class Dog1 extends Animal1{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class Cat1 extends Animal1{
    void meow(){
        System.out.println("Cat is meowing");
    }
}