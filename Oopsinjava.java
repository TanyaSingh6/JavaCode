package OOPS;


/*
public class Oopsinjava {
    // creating a new data type
    public static class Student{       //this is a class
        String name;                //---> data type creation
        int rno;
        double percent;
    }

    public static void main(String[] args) {
        Student s1 = new Student();     //this is a object of student of same class Student     //in x name box we store roll.,name...data  //declaration
        s1.name = "Mahadev";
        s1.rno = 76;
        s1.percent = 95.5;
        System.out.println(s1.name);
        System.out.println(s1.rno + 8);
        System.out.println(s1.percent + 8);

        Student s2 = new Student();   //this is another ocject
        s2.name = "Parwati";              //new variable created
        s2.percent = 97.2;
        s2.rno = 3;
    }
}

//Mahadev
//84
//103.5
*/



/*
import java.util.Scanner;

public class Oopsinjava {
    // creating a new data type
                                        //----> can we write inside main....
    public static class Car{
        String name;
        String type;
        int price;
    }

    public static void main(String[] args) {
        class Student{       //this is a class
            String name;                //---> data type creation
            int rno;                    // this is also write inside
            double percent;
        }


//        Scanner sc = new Scanner(System.in);      // //this is also a type of classes
//        int z = sc.nextInt();

        Car c1 = new Car();
        c1.name = "Alice";
        c1.price = 400000;
        c1.type  = "hatchback";



        Student s1 = new Student();
        s1.name = "Mahadev";
        s1.rno = 76;
        s1.percent = 95.5;
        System.out.println(s1.name);
        System.out.println(s1.rno + 8);
        System.out.println(s1.percent + 8);

        Student s2 = new Student();
        s2.name = "Parwati";
        s2.percent = 97.2;
        s2.rno = 3;
    }
}
//        Mahadev
//        84
//        103.5
*/


/*
public class Oopsinjava {
    // creating a new data type
    //----> can we write inside main....

//    public static void fun(int x){
//        System.out.println(x);
//        return;
//    }

//    public static void fun(String x){
//        System.out.println(x);
//        return;
//    }

    public static void fun(Student x){    --error
        System.out.println(x.name);
        return;
    }

    public static void main(String[] args) {
        String name = "Tanya";
        fun(name);

//        int x = 6;
//        fun(x+5);        //11

        class Student{       //this is a class   //this class limit only under the main class, out of the class there is no limit
            String name;                //---> data type creation
            int rno;                    // this is also write inside
            double percent;
        }

        Student s1 = new Student();
        s1.name = "Mahadev";
        s1.rno = 76;
        s1.percent = 95.5;
        System.out.println(s1.name);
        System.out.println(s1.rno + 8);
        System.out.println(s1.percent + 8);

        fun(s1);

        Student s2 = new Student();
        s2.name = "Parwati";
        s2.percent = 97.2;
        s2.rno = 3;
    }
}
*/



/*
public class Oopsinjava {
    // creating a new data type
    //----> can we write inside main....

    public static class Student{       //this is a class   //this class limit only under the main class, out of the class there is no limit
        String name;                //---> data type creation
        int rno;                    // this is also write inside
        double percent;
    }
    public static void fun(Student x){
        System.out.println(x.name);
        return;
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Mahadev";
        s1.rno = 76;
        s1.percent = 95.5;
        System.out.println(s1.name);
        //updation
        s1.name = "Rahul";
        System.out.println(s1.name);

        fun(s1);        //function call s1     --->answer Mahadev
    }
}
//    Mahadev
//    Rahul
//    Rahul
*/



public class Oopsinjava {
    // creating a new data type
    //----> can we write inside main....

    public static class Student{       //this is a class   //this class limit only under the main class, out of the class there is no limit
        String name;                //---> data type creation
        int rno;                    // this is also write inside
        double percent;
    }
    public static void fun(Student x){
        System.out.println(x.name);
        return;
    }

    public static void change(int x){         //pass by value but in array actual change
        x = 7;
        return;
    }
    public static void change(Student s) {    //pass by reference classes are passed by referces --->  user defiend data types
        s.name = "Khushi";
    }

    public static void main(String[] args) {
        int x = 5;
        System.out.println(x);
        change(x);
        System.out.println(x);

  //      fun(s1);        //function call s1     --->answer Mahadev

        Student s1 = new Student();
        s1.name = "Tanya";
        System.out.println(s1.name);
        change(s1);                   //pass by reference
        System.out.println(s1.name);

    }
}
//   Tanya
//   Khushi
