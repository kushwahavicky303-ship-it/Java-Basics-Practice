package oops;

public class datavalidation {
    public static void main(String args[]){
        System.out.println("data walidation using setter method");
        BankAccount ba = new BankAccount();
        ba.setBankbalance(500000);
        System.out.println(ba.getBankbalance());

        ba.setBankbalance(9500);
        System.out.println(ba.getBankbalance());

    }
}
class BankAccount{
    private double bankbalance;
    public void setBankbalance(double b){
        if(b>=10000){
            bankbalance = b;
        }
        else{
            System.out.println("the amount will be minus");
        }
    }
    public double getBankbalance(){
        return bankbalance;
    }
}
