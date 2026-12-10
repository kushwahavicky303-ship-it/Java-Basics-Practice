package oops;

public class static1 {
    public static void main(String args[]){
        System.out.println("static is learning by me");
        Car c1 = new Car("toyota","fortuner",6000000);
        Car c2 = new Car("suzuki","swift dezire",700000);
        Car c3 = new Car("mahindra","scorpio",2000000);
        Car c4 = new Car("bajaj","ct100",100000);
//        System.out.println(c1.color);
//        System.out.println(c2.color);
//        System.out.println(c3.color);
//        System.out.println(c4.color);
        c1.Display();
        c2.Display();
        c3.Display();
        c4.Display();
    }
}
class Car{
    String brand;
    String model;
    int price;
   static String color = "black";
    Car(String b, String m,int p){
        brand = b;
        model = m;
        price = p;
    }
    void Display(){
        System.out.println("model: " +model);
        System.out.println("brand: " +brand);
        System.out.println("price: " +price);
        System.out.println("color: " +Car.color);

        System.out.println("......................");
    }
    void Running(){
        System.out.println("Car is fater");
    }

}