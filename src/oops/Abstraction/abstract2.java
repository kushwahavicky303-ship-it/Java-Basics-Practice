package oops.Abstraction;

public class abstract2 {
    public static void main(String args[]){
        System.out.println("abstract class using construction");
        Car c = new Car();
        c.start();
        c.stop();
    }
}
abstract class Vehicle{
    Vehicle(){
        System.out.println("Vehicle constructor called");
    }
    abstract void start();
    void stop(){
        System.out.println("Vehicle stop");
    }
}
class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("Car started");
    }
}