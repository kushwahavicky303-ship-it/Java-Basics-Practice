package oops;

public class constructor1{
    public static void main(String args[]){
        System.out.println("welcome to the contructor creation");
        Animal a = new Animal();
        System.out.println(a.age);
        System.out.println(a.name);
        System.out.println(a.type);
        System.out.println(a.color);
        System.out.println(a.age);
        a.sound();
    }
}
class Animal{
    String name;
    String color;
    int age;
    String food;
    String type;
    Animal(){
        System.out.println("Animals details");
        name = "piti";
        age = 3;
        color = "black";
        type = "pet animals";
        food = "vegetables";
    }
    static void sound(){
        System.out.println("Animals are walking");
    }
}
