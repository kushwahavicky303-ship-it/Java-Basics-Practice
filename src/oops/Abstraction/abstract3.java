package oops.Abstraction;

public class abstract3 {
    public static void main(String args[]) {
        System.out.println("Abstract class withod no abstract constructor and methods");
        SBI sbi = new SBI();
        sbi.display();
    }
}

abstract class Bank {
    void display() {
        System.out.println("Welcome to the Bank:");
    }
}

class SBI extends Bank {

}