package oops;

public class private1 {
    public static void main(String args[]){
        System.out.println("accessing private variables directly: ");
        College c1 = new College();
//        System.out.println(c1.name());//it gives error because variable is private
        System.out.println(c1.getName());//it will work when you use getter method
        System.out.println(c1.fees);//erro
    }
}
class College{
      private String name = "lloyd";
      public int fees = 3000;
      public String getName(){
          return name;
      }

}
