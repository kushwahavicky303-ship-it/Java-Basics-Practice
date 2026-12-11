package oops.Inheritance;

public class Inheritance1 {
    public static void main(String args[]){
        Car c1 = new Car();
        c1.start();
        c1.drive();
        System.out.println("brand is " +c1.brand);


    }
}
class Vehicle{
    String brand = "toyota";
     void start(){
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle{
   void drive(){
        System.out.println("car is driving: ");
    }
}