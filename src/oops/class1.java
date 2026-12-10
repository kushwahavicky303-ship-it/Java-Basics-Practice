package oops;

public class class1 {

    //    public static void main(String args[]){
//        System.out.println("hello");
//        Student s = new Student();
//        s.name = "aditya";
//        s.age = 22;
//        s.course = "btech";
//        s.rollNum = 83729290;
//        System.out.println(s.rollNum);
//        System.out.println(s.age);
//        System.out.println(s.course);
//        System.out.println(s.name);
//        s.details();
//    }
//}
//class Student{
//    String name;
//    int age;
//    int rollNum;
//    String course;
//    void details(){
//        System.out.println("student is studying");
//    }
//}
    public static void main(String args[]) {
        Student s1 = new Student();
    }
}
class Student{
    Student(){
        System.out.println("calling constructor");
    }
}
