
//Create a library management system which is capable of issuing books to the students.
//Book should have info like:
//1.Book name
//2.Book Author
//3.Issued to
//4.Issued on
//User sholud be able to add books, return issued books, issue books
//Assume that all the users are registered with their names in the central database

import java.sql.Array;
import java.util.ArrayList;

class Book{
    private String name, author, issued_to, issue_on;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }

    @Override
    public String toString(){
        return "Book{" +
                "name='" + name + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}
class MyLibrary{
    public ArrayList<Book> books;
        public MyLibrary(ArrayList<Book> books) {
            this.books = books;
        }
        public void addBook(Book book) {
            System.out.println("The book has been added to the library");
            this.books.add(book);
        }
        public void issueBook(Book book, String issued_to) {
            System.out.println("The book has been issue from the library to" + issued_to);
            this.books.remove(book);
        }
        public void returnBook(Book b){
            System.out.println("The Book has been returned");
            this.books.add(b);
        }

}

public class mahadev {
    public static void main(String[] args) {
        ArrayList<Book> bk = new ArrayList<>();
        Book b1 = new Book("Algorithm","CLRS");
        bk.add(b1);
        Book b2 = new Book("Algorithm2","CLRS2");
        bk.add(b1);
        Book b3 = new Book("Algorithm3","CLRS3");
        bk.add(b1);
        Book b4 = new Book("Algorithm4","CLRS4");
        bk.add(b1);
//        bk.add(new Book("Algorithms1","CLRS1"));
//        bk.add(new Book("Algorithms2","CLRS2"));
//        bk.add(new Book("Algorithms3","CLRS3"));
        MyLibrary l = new MyLibrary(bk);
        l.addBook(new Book("algo4","myAuthor"));
        System.out.println(l.books);
        l.issueBook(b3,"Khushi");
        System.out.println(l.books);
        //The book has been added to the library   ---ans without string
        //[Book@5f184fc6, Book@3feba861, Book@5b480cf9, Book@6f496d9f]

//        The book has been added to the library--answer
//        [Book{name='Algorithm', author='CLRS'}, Book{name='Algorithm', author='CLRS'}, Book{name='Algorithm', author='CLRS'}, Book{name='Algorithm', author='CLRS'}, Book{name='algo4', author='myAuthor'}]
//        The book has been issue from the library toKhushi
//        [Book{name='Algorithm', author='CLRS'}, Book{name='Algorithm', author='CLRS'}, Book{name='Algorithm', author='CLRS'}, Book{name='Algorithm', author='CLRS'}, Book{name='algo4', author='myAuthor'}]
    }
}




/*
//Create a javadox from a java program using and without using intellij Idea
//Create a class and a method with deprecated annotation.What is its effect on program execution
//Create an interface and generate an instance from it.
//Write a program to generate multiplication table of a given number and write it to a file.


import java.io.FileWriter;
import java.io.IOException;

class MyDeprecated{
    @Deprecated
    void meth1(){
        System.out.println("I am a method 1");
    }
}
interface MyInt{
    void display();
}
public class mahadev {
    public static void main(String[] args) {
//        MyDeprecated d = new MyDeprecated();
//        d.meth1();        //java now not use this method but still we use
//        MyInt i = () -> System.out.println("I am display");

        int i = 5;
        String table = "";
        for (int j=0; j<10; j++){
            table += i+ "X"+(j +1) + "="+ i*(j+1);
            table += "\n";
        }

        try {
            FileWriter fileWriter = new FileWriter("mahadev.txt");                                  //this ans print in file
 //           fileWriter.write("this is our first java course\nOkay now bye");
            fileWriter.write(table);                             //ans--5 table print in file
            fileWriter.close();
        }catch(IOException e){
            e.printStackTrace();


        };

    }
}  */




/*
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class mahadev {
    public static void main(String[] args) throws IOException {

        //Code to ceate a new file
        File myFile = new File("mahadev.txt");
        try {
            myFile.createNewFile();
        } catch (IOException e) {
            System.out.println("Unable to create this file");
            e.printStackTrace();

        }
        //Code to write a new file
        try {
            FileWriter fileWriter = new FileWriter("mahadev.txt");                                  //this ans print in file
            fileWriter.write("this is our first java course\nOkay now bye");
            fileWriter.close();
        }catch(IOException e){
            e.printStackTrace();
        }

        //Reading a File
        File myFile = new File("mahadev.txt");
        try{
            Scanner sc = new Scanner(myFile);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();             //for closing thhe the file
        } catch(FileNotFoundException e){
            e.printStackTrace();         //this is our first java course--ans of reading
                                         // Okay now bye
        }

        //Deleting a file
        File myFile = new File("mahadev.txt");
        if(myFile.delete()){
            System.out.println("I have deleted:" + myFile.getName());
        }
        else{                                                         //I have deleted:mahadev.txt--ans
            System.out.println("Some problem occurred while deleting the file");
        }


    }
} */


/*
//Java Generic
import java.util.ArrayList;
import java.util.Scanner;

class MyGeneric<T1, T2>{
    int val;
    private T1 t1;
    private T2 t2;

    public T2 getT2() {
        return t2;
    }

    public void setT2(T2 t2) {
        this.t2 = t2;
    }

    public MyGeneric(int val, T1 t1, T2 t2){
        this.val = val;
        this.t1 = t1;
        this.t2 = t2;
    }

    public int getVal() {
        return val;
    }

    public T1 getT1() {
        return t1;
    }

    public void setT1(T1 t1) {
        this.t1 = t1;
    }
}
public class mahadev {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList();
//        ArrayList<Int> arrayList = new ArrayList();   //produce --error
 //       arrayList.add("str1");
        arrayList.add(54);
        arrayList.add(643);
//        arrayList.add(new Scanner(System.in));
        int a = (int) arrayList.get(0);                 //no need to write (int) by the help of java Generics
//        int a = arrayList.get(2);
//       System.out.println(a);          //ans--643
        MyGeneric<String, Integer> g1 = new MyGeneric(23,"MyString is my string", 45);
        String str = g1.getT1();
        Integer int1 = g1.getT2();
        System.out.println(str + int1);           //MyString is my string45--ans
    }
}         */




/*
import java.util.ArrayList;
import java.util.Scanner;

public class mahadev {
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("str1");
        arrayList.add(54);
        arrayList.add(643);
        arrayList.add(new Scanner(System.in));
        int a = (int)arrayList.get(2);
        System.out.println(a);          //ans--643
    }
}  */




/*                                                   //Lamba Expression
@FunctionalInterface
interface DemoAno{
    void meth1(int a);

}

//class HarryFune implements DemoAno{                                //no need for Lamba Expression
//    @Override
//    public void meth1(){
//        System.out.println("This is method 1");
//    }
/o/}

public class mahadev {
    public static void main(String[] args) {
//        DemoAno obj = new HarryFune();
//        obj.meth1();
        DemoAno obj = (a)->{
            System.out.println("I am method1 from this lamba " + a);       //I am method1 from this lamba 6
        };
        obj.meth1(6);
    }
}  */






/*
                                                                //Anonnymous Class
interface DemoAno{
    void meth1();
    void meth2();
}
class AnonyDemo implements DemoAno {
    public void display() {
        System.out.println("Hello");

    }

    @Override
    public void meth1() {
        System.out.println("I am meth1");

    }

    @Override
    public void meth2() {
        System.out.println("I am meth2");

    }

}
public class mahadev {

    public static void main(String[] args) {
//        DemoAno obj = new AnonyDemo();    //ans-I am meth1                 //3 method
//        obj.meth1();
//        AnonyDemo obj = new AnonyDemo();          //1 method ke liye
//        obj.meth1();                                                         //ans--I am meth1
        //Anonnymous Class--
       DemoAno obj = new DemoAno() {         //or YE ek Anony class h class nhi hai tab bhi ek class hai   //yaha se second method hai
           @Override
           public void meth1() {
               System.out.println("I am meth1");

           }

           @Override
           public void meth2() {                                  //I am meth1---ans
               System.out.println("I am meth2");

           }
       };
       obj.meth1();
    }
}              */



/*
@FunctionalInterface                                     //use for checking functional interface or not
interface myFunctionalInterface{
    void thisMethod();
    void thisMethod2();

}
class NewPhone extends Phone{
    @Override
    public void showTime(){                        //superclass method override
        System.out.println("Time is 8PM");
    }
    @Deprecated
    public int sum(int a, int b) {
        return a+b;
    }
}

public class mahadev {
    public static void main(String[] args) {
        @SuppressWarnings("deprecation")                      //this use for hide deprecated method or compiler ki awaj ko dabana
        NewPhone phone = new NewPhone();
        phone.showTime();        //sum(int,int)in com.company.NewPhone has been deprecated:17--anserror

        phone.sum(5, 6);
    }
}     */






/*
//package com.company
/**
 * this is a good class
 */                                /*
public class mahadev {
    /**
     *
     * @param args these are arguments supplied to the command line
     */
/*
    public static void main(String[] args) {
        System.out.println("I am main method");

    }

    /**
     * Hello this is a method and this is a most beatiful method in this class
     * @param i This is a the first number to add
     * @param j this is a second number to add
     * @return Sum of to numbers as an intergers
     * @throwws Exception if i is 0
     * @deprecated this method is a deprecated please use + Operator
     */
/*
    public int add(int i, int j) throws Exception{
        if(i==0){
            throw new Exception();
        }
        int c;
        c = i+j;
        return c;
    }
}   */





/*
package com.company;
//java 14 javadoc---search
/**
 * this class is to demonstrate what javadoc is and how it is used in the java industry           //this is a description
 * this is a italic</i> word <p>this is a new paragraph</p>                                      //you can also use html
 * @author Khushi (CodeWithKhushi)
 * @version 0.1
 * @since 2002
 * @see <a href ="https://docs.oracle.com/en/java/javase/14/docs/api/index.html" targe="_blank">"java Docs</a>

public class mahadev {

        public void add(int a, int b){
            System.out.println("The sum is:+ a+b");
        }

    public static void main(String[] args) {
        System.out.println("This is my main method");    //This is my main method---this is ans but not real ans
    }
}*/



//C:\Users\iitia\IdeaProjects             //jacadoc  ----for making your javadoc
//C:\Users\iitia



/*
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.ArrayList;
import java.util.HashSet;
public class mahadev {
    public static void main(String[] args) {
        //Create an ArrayList and store names of 10 students inside it.Put it using a for each loop
        ArrayList ar = new ArrayList();
        ar.add("Student 1");     //Student1--ans
        ar.add("Student 2");     //Student2
        ar.add("Student 3");     //....so.on
        ar.add("Student 4");
        ar.add("Student 5");
        ar.add("Student 6");
        ar.add("Student 7");
        ar.add("Student 8");
        ar.add("Student 9");
        ar.add("Student 10");
        for(Object o: ar){
 //           System.out.println(ar); ---just try for knowledge
            System.out.println(o);
        }

        //Create a set in java try to store duplicate elements inside this set and verify that only one instance is stored.
        HashSet<Integer> s = new HashSet();
        s.add(5);
        s.add(6);
        s.add(46);
        s.add(68);
        s.add(9);
        s.add(6);
        System.out.println(s);                              //[68, 5, 6, 9, 46]--ans

        //Use the date class in Java to print time in the following format 21:47:02
        Date d = new Date();
        System.out.println(d.getHours()+ ":" + d.getMinutes() + ":" + d.getSeconds());      //21:27:12--ans


        //Repeat 2 using the calendra class
        Calendar c =Calendar.getInstance();
        System.out.println(c.get(Calendar.HOUR) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));     //d.getSeconds());       //9:31:50--ans---//9:34:48
        System.out.println(c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));     //21:37:16

        //Repeat 2 using the java.time API
        LocalDateTime dt = LocalDateTime.now();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("H:m:s");
        String myDate = dt.format(df);
        System.out.println(myDate);
    }
}          */




/*
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class mahadev {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();  //this is a date
        System.out.println(dt);        //2024-11-04T19:25:01.072634 ---ans

        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy--E H:m a");     //or("dd-MM-yyyy||");    //this is a format      //04-11-2024||---ans--//-04/11/2024   //04/11/2024--Mon 19:33 pm
        DateTimeFormatter df2 = DateTimeFormatter.ISO_LOCAL_DATE;
        String myDate = dt.format(df);                                      //Creating date string using date and format
//        String myDate = dt.format(df2);                                   //2024-11-04---ans
        System.out.println(myDate);
    }
}           */



/*
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class mahadev {
    public static void main(String[] args) {
        LocalDate d = LocalDate.now();
        System.out.println(d);                             //2024-11-04

        LocalTime t = LocalTime.now();
        System.out.println(t);                            //08:12:24.463468700

        LocalDateTime dt = LocalDateTime.now();
        System.out.println(dt);                           //2024-11-04T08:12:24.463468700
    }
}    */



/*
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class mahadev {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        System.out.println(c.getTime());                                             //Mon Nov 04 07:53:21 IST 2024
        System.out.println(c.get(Calendar.DATE));                                    //4
        System.out.println(c.get(Calendar.SECOND));                                 //21
        System.out.println(c.get(Calendar.HOUR));                                   //7
        System.out.println(c.get(Calendar.HOUR_OF_DAY));                            //7
        System.out.println(c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));         //7:56:30
        GregorianCalendar cal = new GregorianCalendar();
        System.out.println(cal.isLeapYear(2024));                                   //true---means 2024 is a leap year
        System.out.println(TimeZone.getAvailableIDs()[0]);                          //Africa/Abidjan
        System.out.println(TimeZone.getAvailableIDs()[1]);                          //Africa/Accra
        System.out.println(TimeZone.getAvailableIDs()[2]);                          //Africa/Addis_Ababa

    }
}  */




/*
//CALENDRA
import java.util.Calendar;
import java.util.TimeZone;

public class mahadev{
    public static void main(String[] args) {
//        Calendar c = Calendar.getInstance();
//        System.out.println(c.getCalendarType());           //gregory ----ans
//        System.out.println(c.getTimeZone());               //sun.util.calendar.ZoneInfo[id="Asia/Calcutta",offset=19800000,dstSavings=0,useDaylight=false,transitions=7,lastRule=null]

 //       Calendar c = Calendar.getInstance(TimeZone.getTimeZone("Asia/Singapur"));     --NOT do like this
        Calendar c = Calendar.getInstance();                 //ans---gregory     Asia/Calcutta
        System.out.println(c.getCalendarType());
        System.out.println(c.getTimeZone().getID());         //GMT--ans when aisa line printed
    }
}  */




/*
//Class Date
import java.util.Date;
public class mahadev {
    public static void main(String[] args) {
//        System.out.println(Long.MAX_VALUE);                    //9223372036854775807  --answer
//        System.out.println(System.currentTimeMillis());        //1730661977136
        Date d = new Date();
        System.out.println(d);
        System.out.println(d.getTime());                        //1730662203956
        System.out.println(d.getDate());                        //4
        System.out.println(d.getSeconds());                     //3
        System.out.println(d.getYear());                        //124

    }
}   */



/*
//Date and time
public class mahadev {
    public static void main(String[] args) {
        System.out.println(System.currentTimeMillis());    //give time in millisecond after 1 jan 1970   //ans--1730660736668
        System.out.println(System.currentTimeMillis()/1000/3600/24/365);      //ans--54
    }
}   */



/*
import java.util.HashMap;
import java.util.HashSet;

//HASHING TECHNIQUE   (11%10means table list=1) for array position
public class mahadev {
    public static void main(String[] args) {
        HashSet<Integer> myHarshSet = new HashSet<>(6,0.5f);
        myHarshSet.add(6);
        myHarshSet.add(8);
        myHarshSet.add(3);
        myHarshSet.add(11);
        myHarshSet.add(11);     //this 11 is not add because repeated value not add in harshset
        System.out.println(myHarshSet);           //ans--[8, 3, 11, 6]
                                                 //clone()--object returns shallow copy of this harshSet
    }
}



/*
import java.util.ArrayDeque;
public class mahadev {
    public static void main(String[] args) {
        ArrayDeque<Integer> ad1 = new ArrayDeque<>();
        ad1.add(6);
        ad1.add(56);
        ad1.add(9);
        ad1.addFirst(2);                                       //add 2 in first position   //for spection value use offerFirst(e) means addFirst, pollFirst()  means removefirst,peekFirst() means getfirst
        System.out.println(ad1.getFirst());                       //this method show first element
    }
}   */




/*
//Linked List
import java.lang.reflect.Array;
import java.util.*;

public class mahadev {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();              //(5) intial position not right in linkedlist
        l2.add(15);
        l2.add(18);
        l2.add(19);

        l1.add(6);
        l1.add(7);
        l1.add(4);
        l1.add(6);
        l1.add(0,5);
        l1.add(0,1);
        l1.addAll(l2);
        l1.addAll(0,l2);
        l1.addLast(676);                             //this add 676 in last    //this method not present in arraylist
        l1.addFirst(788);                            //this add 788 in last   //ans--788, 566, 18, 19, 1, 5, 6, 7, 4, 6, 15, 18, 19, 676,
        //       l1.clear();
        System.out.println(l1.contains(27));
        System.out.println(l1.indexOf(7));
        System.out.println(l1.indexOf(159));
        System.out.println(l1.lastIndexOf(159));
        l1.set(1, 566);
        //       l1.subList(1,3);
        //       l1.retainAll(l2);

        for(int i=0; i<l1.size(); i++){
            System.out.print(l1.get(i));
            System.out.print(", ");
        }
    }
} */




/*
//Collection Framework
//ArrayLIST
import java.lang.reflect.Array;
import java.util.*;

public class mahadev {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        ArrayList<Integer> l2 = new ArrayList<>(5);
        l2.add(15);
        l2.add(18);
        l2.add(19);

        l1.add(6);
        l1.add(7);
        l1.add(4);
        l1.add(6);
        l1.add(0,5);
        l1.add(0,1);
        l1.addAll(l2);                                   //this use for add l2 in l1
        l1.addAll(0,l2);                           //this add l2 in l1 from starting
 //       l1.clear();                                    //this use for clear l1
        System.out.println(l1.contains(27));             //this show that array contain 27 or not ans in true or false
        System.out.println(l1.indexOf(7));               //this show which value on 7 position is ---6
        System.out.println(l1.indexOf(159));             //ans --- is -1 becauce 159 is not present
        System.out.println(l1.lastIndexOf(159));      //ans --- is -1 becauce 159 is not last index last index is 19
        l1.set(1, 566);                                  //add 566 in 1 position
 //       l1.subList(1,3);                               //this method is used to get elements from index 1 to 3(excluding 3)
 //       l1.retainAll(l2);                              //this method remove all elements from l1 that are not present in l2. hence only common element are retained.

        for(int i=0; i<l1.size(); i++){
            System.out.print(l1.get(i));               //.get() help to find position array value
            System.out.print(", ");                   //15, 18, 19, 1, 5, 6, 7, 4, 6, 15, 18, 19, ---Ans
        }
    }
} */

// false       --ans
//        6
//        -1
//        -1
//        15, 566, 19, 1, 5, 6, 7, 4, 6, 15, 18, 19,






//Ques-You have to create a custom calculator which throws the following exceptions: which throws the following exception
//1 + -> Addition
//2 - -> Subtraction
//3 * -> Multiplication
//4 / -> Division     which throw the following excetions
//   1. Invalid input Exception ex: 8 & 9
//   2. Cannot divide by 0 Exception
//   3. Max Input Exception if any of the inputs is greater than 100000
//   4. Max Multiplier Reached Exception - Don't allow any multiplication input to the greater than 7000

/*
class InvalidInputException extends Exception{
    public String toString(){
        return "Cannot add 8 and 9";
    }
    public String getMessage(){
        return "I am getMessage()";
    }
}
class MaxInputException extends Exception{
    public String toString(){
        return "Input cant be greater than 100000";
    }
    public String getMessage(){
        return "I am getMessage()";
    }
}
class CannotDivideByZeroException extends Exception{
    public String toString(){
        return "Cannot divide by 0";
    }
    public String getMessage(){
        return "I am getMessage()";
    }

}
class MaxMultiplyInputException extends Exception{
    public String toString(){

        return "input Cannot cannot be greater than 7000 while multiplying";
    }
    public String getMessage(){

        return "I am getMessage()";
    }

}
class CustomCaculator {
    double add(double a, double b) throws InvalidInputException,MaxInputException{
        if(a>100000|| b>100000){
            throw new MaxInputException();
        }

        if(a==8|| b==9) {
            throw new InvalidInputException();
        }
        return a + b;
    }
    double subtract(double a, double b) throws MaxInputException{
        if(a>100000|| b>100000){
            throw new MaxInputException();
    }
        return a - b;
    }
    double multiply(double a, double b) throws MaxInputException, MaxMultiplyInputException{
        if(a>100000|| b>100000){
            throw new MaxInputException();
    }
        else if(a>7000 ||b>7000){
            throw new MaxMultiplyInputException();
        }
        return a * b;
    }
    double divide(double a, double b)throws CannotDivideByZeroException ,MaxInputException{
        if(a>7000||b>7000){
            throw new MaxInputException();
        }
        if(b==0){
            throw new CannotDivideByZeroException();
        }
        return a / b;
    }

}
public class mahadev {
    public static void main(String[] args) throws InvalidInputException, CannotDivideByZeroException, MaxInputException,MaxMultiplyInputException {
        CustomCaculator c = new CustomCaculator();
     //   c.add(6,9);
     //   c.divide(6,0);
     //   c.divide(600000000,40);
      c.multiply(5,78888888);                             //   Exception in thread "main" Cannot divide by 0---answer
                                                                //   at CustomCaculator.divide(mahadev.java:384)
                                                                //   at mahadev.main(mahadev.java:394)
                                                                //   Exception in thread "main" Input cant be greater than 100000----or second answer
                                                                //   at CustomCaculator.multiply(mahadev.java:372)
                                                                //   at mahadev.main(mahadev.java:396)
    }
}               */








/*
//Write a program that prints "haha" during Arithmetic Exception and "Hehe" during an illegal argument exception
//WAP that allows you to keep accessing an array until a valid index is given. If max retries exceed 5 print "Error"
//Modify program in q3 to throw a custom exception if max reties are reached.

import java.util.Scanner;

public class mahadev {
    public static void main(String[] args) {
        //problem 1
        //Syntax Error- int a =7
        int age = 78;
        int year_born = 2000-78;  //Logical Error
//        System.out.println(6/0);  //exception

        //problem 2
        try{
            int a = 666/0;
        }
        catch(IllegalArgumentException e){
            System.out.println("hehe");
        }
        catch (ArithmeticException e){
            System.out.println("haha");
        }

        //problem 3
        boolean flag = true;
        int [] marks = new int[3];
        marks[0] = 7;
        marks[1] = 56;
        marks[2] = 6;
        Scanner Sc = new Scanner(System.in);
        int index;
        int i = 0;

        while(flag && i<5){
            try {
                System.out.println("Enter the value of index");
                index = Sc.nextInt();
                System.out.println("The value of marks[index] is" + marks[index]);
                break;
            }
            catch (Exception e) {
                System.out.println("Invalid index");
                i++;

            }
        }
        //problem 4
        if(i>=5){
            System.out.println("Error");
        }


    }
}
//Enter the value of index     --answer
//4
//Invalid index
//Enter the value of index
//8
//Invalid index........
//Error     */




/*
//Finally Block
public class mahadev {
    public static int greet(){
        try{
            int a = 50;
            int b = 0;
            int c = a/b;
            return c;
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("This is the end of the function");
        }
        return -1;

    }
    public static void main(String[] args) {
        int k = greet();
        System.out.println(k);
        int a = 7;
        int b = 9;
        while(true){
            try{
                System.out.println(a/b);
            }
            catch (Exception e) {
                System.out.println(e);
                break;
            }
            finally{
                System.out.println("I am finally for value of b = "+ b);
            }
            b--;
        }


//        try{                                 //its means you can use try with finally
//            System.out.println(5/0);
//        }
//        finally{
//            System.out.println("yes this is a finally");


//        java.lang.ArithmeticException: / by zero         --answer
//        This is the end of the function
//                -1
//        0
//        I am finally for value of b = 9
//        0
//        I am finally for value of b = 8
//        1
//        I am finally for value of b = 7
//        1
//        I am finally for value of b = 6
//        1
//        I am finally for value of b = 5
//        1
//        I am finally for value of b = 4
//        2
//        I am finally for value of b = 3
//        3
//        I am finally for value of b = 2
//        7
//        I am finally for value of b = 1
//        java.lang.ArithmeticException: / by zero
//        I am finally for value of b = 0

    }
}             */





/*
//Finally Block
public class mahadev {
    public static int greet(){
        try{
            int a = 50;
            int b = 0;
            int c = a/b;          //yha diya gaya h ki a/b divide hine ke baad return hom jao phir bhi finally wala line excute hua
            return c;
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("This is the end of the function");
        }
        return 0;  //or return -1  //let -1 means error

    }
    public static void main(String[] args) {
      //  greet();
      int k = greet();                          //java.lang.ArithmeticException: / by zero  ---answer
        System.out.println(k);                 //This is the end of the function
                                                //0

    }
}     */





/*
public class mahadev {
    public static void main(String[] args) {
        try{
            int a = 5;
            int b = 0;
            int c = a/b;
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("This is the end of the program");             //java.lang.ArithmeticException: / by zero   --ans
                                                                              //This is the end of the program
        }

    }
}  */




/*
import javax.imageio.stream.ImageInputStream;
class NegativeRadiusException extends Exception {
    public String toString() {             //---this is a custom excetion
        return "Radius cannot be negative!";

    }

    public String getMessage() {
        return "Radius cannot be negative!";
    }
}
public class mahadev {
    public static double area(int r) throws NegativeRadiusException {
        if (r < 0) {
            throw new NegativeRadiusException();
        }

        double result = Math.PI * r * r;
        return result;
    }


    public static int divide(int a, int b) throws ArithmeticException {
        //Made by harry
        int result = a / b;
        return result;
    }

    public static void main(String[] args) {
        //Shivam - uses divide function created by Harry
        try {
            //           int c = divide(6,0);         //comment just for area ke liye otherwise write
            //           System.out.println(c);

            double ar = area(6);  //ans--113.09733552923255
            System.out.println(ar);
        } catch (Exception e) {
            System.out.println("Exception");        //ans--Exception
        }
    }
}                */




/*
import java.util.Scanner;
//class MyMaxException extends Exception{
//    public String toString(){
//        return "Age cannot be greater than 125";
//
//    }
//    public String getMessage(){
//        return "Make sure that the value of age entered is correct";
//    }
//}

class MyException extends Exception{
    public String toString(){
        return "I am toString()";
 //       return super.toString() + "I am String()";

    }
    public String getMessage(){
        return "I am getMessage()";

 //       return super.getMessage() + "I am getMessage()";
    }                                                                                 //5
}                                                                                     //nullI am getMessage
public class mahadev {
    public static void main(String[] args) {
        int a = 8;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        if (a<99) {
            try {
            //    throw new MyException();                                       //ans ke liye ye line important h but sirf 23 line ke liye comment kr rhe h
                throw new ArithmeticException("This is an exception");
            } catch (Exception e) {                                                     //5        -ans
                System.out.println(e.getMessage());                                     //I am getMessage
                System.out.println(e.toString());                                       //I am toString
                System.out.println(e);                                                 //I am toString
                e.printStackTrace();                                                   //Finished
                System.out.println("Finished");                                        //Yes Finished
            }                                                                          //I am toString()
                                                                                      //         at mahadev.main(mahadev.java:22)
            System.out.println("Yes Finished");
        }

    }
}              */





/*
import java.util.Scanner;
public class mahadev {                                                    //---Nested try
    public static void main(String[] args) {
        int[] marks = new int[3];
        marks[0] = 7;
        marks[1] = 56;
        marks[2] = 6;
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        while (flag) {
            System.out.println("Enter the value of index:");
            int ind = sc.nextInt();
            try {
                System.out.println("Welcome to video no 82");
                try {
                    System.out.println(marks[ind]);
                    flag = false;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Sorry this index does not exist");
                    System.out.println("Exception in level 2");
                }
            } catch (Exception e) {
                System.out.println("Exception in level 1");
            }
        }
        System.out.println("Thanks for using this program");

    }
}
  //  Enter the value of index:                                           //  Enter the value of index:
 //   5                                                                   //2                                ---another answer
 //   Welcome to video no 82          ---answer                           //   Welcome to video no 82
 //   Sorry this index does not exist                                    // 6
 //   Exception in level 2                                               //Thanks for using this program
//    Enter the value of index:
*/





/*
import java.util.Scanner;

public class mahadev {
    public static void main(String[] args) {
        int [] marks = new int[3];
        marks[0] = 7;
        marks[1] = 56;
        marks[2] = 6;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array index");
        int ind = sc.nextInt();

        System.out.println("Enter the number you want to divide the value with");
        int number = sc.nextInt();
        try{
            System.out.println("The value at array index entered is:" + marks[ind]);
            System.out.println("The value of array- value/number is:" + marks[ind]/number);
        }
        catch (ArithmeticException e){
            System.out.println("ArithmeticException");
            System.out.println(e);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException");
            System.out.println(e);
        }
        catch (Exception e) {
            System.out.println("Some exception occured!");
            System.out.println(e);
        }

    }
} // Enter the array index
  // 6
  //Enter the number you want to divide the value with
  //2
  //ArrayIndexOutOfBoundsException
  //java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 3

 */





/*
public class mahadev {
    public static void main(String[] args) {
        int a = 6000;
        int b = 0;
        //without try:
//        int c = a/b;
//        System.out.println("The result is" + c);          //then not give end of the program   ---exit and give error

        //with try
        try{
            int c = a/b;
            System.out.println("The result is" + c);
        }
        catch(Exception e){
            System.out.println("We failed to divide.Reason:");
            System.out.println(e);
        }
        System.out.println("End if the program");
               //  We failed to divide.Reason:
               //   java.lang.ArithmeticException: / by zero
               //    End if the program

    }
}         */




//Types of error   Syntax, Logical, Runtime error
/*
import java.util.Scanner;
public class mahadev {
    public static void main(String[] args) {
        //write a prime number
        System.out.println(2);                         //   ----LOGICAL ERROR
        for (int i=1; i<5; i++){
            System.out.println(2*i+1);
        }

        int k;
        Scanner sc = new Scanner(System.in);         //RUNTIME ERROR
        k = sc.nextInt();
        System.out.println("Interger part of 1000 divided by k is" + 1000/k);   //IF ENTER 0 THEN GIVE ERROR
    }
}       */



//public class mahadev {
//    public static void main(String[] args) {
//        int a = 5    //
//        int b = 9;
//        c = 0;       //                       --SYNTAX ERROR
//        System.out.println(a+b);
//
//    }
//}




/*
//you have to create a package named com.codewithharry.shape
//this package should have individual classes for Rectangle, Square, Circle, Cylinder, Sphere
//these classes should have inheritance to properly manage the code
//include methods like volume, surface area and getters/setters for dimensions
import static java.lang.Math.*;
class Shape{                                   //public hoga class se phale
    int dim1,dim2;
    Shape(int dim1, int dim2){
        this.dim1 = dim1;
        this.dim2 = dim2;
    }

    public int getDim1() {

        return this.dim1;
    }
    public int getDim2() {
        return this.dim2;
    }

    public void setDim1(int dim1) {

        this.dim1 = dim1;
    }
    public void setDim2(int dim2) {
        this.dim2 = dim2;
    }
}
class Rectangle extends Shape{
    Rectangle(int dim1, int dim2){
        super(dim1, dim2);
    }
    public int area(){
        return this.dim1*this.dim2;
    }
}
class Square extends Shape {
    Square(int dim1) {
        super(dim1, -1);             //-1 means dimension not exist
    }

    public int area() {
        return this.dim1 * this.dim2;
    }
}
class Circle extends Shape{
    Circle(int dim1){
        super(dim1, -1);
    }
    public Double area(){
        return Math.PI*this.dim1*this.dim1;
    }
}
class Cyclinder extends Shape{
    Cyclinder(int dim1, int dim2){
        super(dim1, dim2);
    }
    public double area(){
        return 2* Math.PI * this.dim1 *(this.dim2+ this.dim1);
    }
}
class Sphere extends Shape {
    Sphere(int dim1, int dim2) {
        super(dim1, dim2);
    }

    public double area() {
        return 4 * Math.PI * this.dim1 * this.dim2;
    }
}
public class mahadev {
    public static void main(String[] args) {
        System.out.println("Hello Khushi");
    }
}         */




/*
class Square{
    public int side;

    public int getSide(){
        return this.side;
    }
    public void setSide(int side){
        this.side = side;
    }
    public Square(int side){
        this.side = side;
    }
    public int area(){
        return this.side*this.side;
    }
}
class Rectangle {
    public int length;
    public int breadth;

    public int getLength() {
        return this.length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getBreadth() {
        return breadth;
    }
    public void setBreadth(int breadth){
        this.breadth = breadth;
    }
    public Rectangle(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
    }
    public int area(){
        return this.length*this.breadth;
    }
}
class Circle{
    public int radius;

    public int getRadius(){
        return this.radius;
    }
    public void setRadius(int radius){
        this.radius = radius;
    }
    public Circle(int radius){
        this.radius = radius;
    }
    public double area(){
        return Math.PI*this.radius*this.radius;
    }
}
class Cuboid extends Rectangle{
    int height;
    public int getHeight(){
        return this.height;
    }
    public void setHeight(int height){
        this.height = height;
    }
    public Cuboid(int length,int breadth,int height){
        super(length,breadth);
        this.height = height;
    }
    public double Volume(){
        return this.length*this.breadth*this.height;
    }
}
class Sphere extends Circle{
    public Sphere(int radius){
        super(radius);
    }
    public double Volume(){
        return 4/3*Math.PI*this.radius*this.radius;
    }
}
public class mahadev {
    public static void main(String[] args) {
        System.out.println("This is my solution for Exercise 5");
    }
}        */




/*
import javax.management.MBeanAttributeInfo;

//Write a program to print "good Morning" and "Welcome" Continuously ont the screeen in java using threads
//Add a sleep method
//demonstrate getPriority() and setPriority() methods in java Threads
// HOW GET state in given thread
//how do you get reference to the current thread in java
class Practice13 extends Thread{
    public void run() {
        while(true) {                                                 //ERROR IN THIS QUES
            try {
                Thread.sleep(200);
            }
            catch(Exception e) {
            System.out.println("Good Morning");
        }

    }
}
class Practice13b extends Thread{
    public void run(){
//        while(false) {
//            try {
//                Thread.sleep(200);
//            } catch (Exception e) {
//                System.out.println("Welcome");
//            }
//        }
//   }
    }

}
public class mahadev {
        public static void main (String[] args) {
            Practice13 p1 = new Practice13();
            Practice13b p2 = new Practice13b();      // --give error in this line otherwise right
            //   p1.setPriority(6);    //6                 //
            //   p2.setPriority(9);    //9                 //  |
            System.out.println(p1.getPriority());  //if priority in // then ans---is 5  5
            System.out.println(p2.getPriority());          //5 -------ans
            System.out.println(p2.getState());             //5
//        p1.start();                                     //NEW
            p2.start();                                   //RUNNABLE
            System.out.println(p2.getState());
            System.out.println(Thread.currentThread().getState());
        }

}    */






/*                                           //search method oracle
class MyNewThr1 extends Thread {
    public void run() {
        int i = 0;
        while(true) {
            System.out.println("I am a thread");
            try {
                Thread.sleep(455);                             //sleep for 455 milli sec
            }catch (InterruptedException e){
               e.printStackTrace();
            }


            i++;
        }
    }
}
class MyNewThr2 extends Thread {
    public void run() {
        while (true) {
            System.out.println("Thank you");
        }
    }
}
public class mahadev {
    public static void main(String[] args) {
        MyNewThr1 t1 = new MyNewThr1();
        MyNewThr2 t2 = new MyNewThr2();
        t1.start();
//       try {
//            t1.join();   //t1 khatam hone ke baad t2 ko cpu milega     //uswe try so not give erroe when join use because sometime sart work kill ho gaya hota hai
//        }
//        catch(Exception e){
//            System.out.println(e);
//        }
        t2.start();
    }
}               */





/*
class MyNewThr1 extends Thread {
    public void run() {
        int i = 0;
        while(i<500) {
            System.out.println("I am a thread");
            i++;
        }
    }
}
class MyNewThr2 extends Thread {
    public void run() {
        while (true) {
            System.out.println("Thank you");
        }
    }
}
public class mahadev {
    public static void main(String[] args) {
        MyNewThr1 t1 = new MyNewThr1();
        MyNewThr2 t2 = new MyNewThr2();
        t1.start();
        try {
            t1.join();   //t1 khatam hone ke baad t2 ko cpu milega     //uswe try so not give erroe when join use because sometime sart work kill ho gaya hota hai
        }
        catch(Exception e){
            System.out.println(e);
        }
        t2.start();
    }
}            */




/*
//Java Thread Priority
class MyThr1 extends Thread{
    public MyThr1(String name){
        super(name);
    }
    public void  run(){
        int i = 34;

        while(true){                                      //which thread gets executed is highly dependent on the OS!   & higher pirority--self notes
 //           System.out.println("I am a thread");
            System.out.println("Thank you" + this.getName());
        }
    }
}
public class mahadev{
        public static void main(String[] agrs){
            //Ready queue: T1 T2 T3 T4
            MyThr1 t1 = new MyThr1("Khushi");
            MyThr1 t2 = new MyThr1("Tanya");
            MyThr1 t3 = new MyThr1("Aryan");
            MyThr1 t4 = new MyThr1("Abhi");
            MyThr1 t5 = new MyThr1("Shahrukh(Most Important");
            t5.setPriority(Thread.MAX_PRIORITY);
            t1.setPriority(Thread.MIN_PRIORITY);
            t2.setPriority(Thread.MIN_PRIORITY);
            t3.setPriority(Thread.MIN_PRIORITY);
            t4.setPriority(Thread.MIN_PRIORITY);
            t1.start();
            t2.start();
            t3.start();
            t4.start();
            t5.start();
        }

}           */




/*
class MyThr extends Thread{                             //method2 is---- Thread(Runnable r,String name)
    public MyThr(String name){                          //another is---threadGroup
        super(name);
    }
    public void  run(){
        int i = 34;
        System.out.println("Thank you");
//        while(true){
//            System.out.println("I am a thread");
//        }
    }
}
public class mahadev{
    public static void main(String[] args){
        MyThr t1 = new MyThr("Khushi");
        MyThr t2 = new MyThr("Tanya");
        t1.start();
        t2.start();                                                                //ans--Thank you
        System.out.println("The id of the thread t is " + t1.getId());             //the id of the t is 22
        System.out.println("The name of the thread t is " + t1.getName());         //the name of the t is Khushi
        System.out.println("The id of the thread t is " + t2.getId());             //the id of the t2 is 23
        System.out.println("The name of the thread t is " + t2.getName());         //the name of the t2 is Tanya

    }
}             */




/*       //Thread chapter13
class MyThreadRunnable1 implements Runnable{
    public void run(){
        System.out.println("i am thread 1 not a threat");
        System.out.println("i am thread 1 not a threat");
        System.out.println("i am thread 1 not a threat");
        System.out.println("i am thread 1 not a threat");
        System.out.println("i am thread 1 not a threat");
        System.out.println("i am thread 1 not a threat");
    }
}
class MyThreadRunnable2 implements Runnable {
    public void run() {
        System.out.println("i am thread 2 not a threat");
        System.out.println("i am thread 2 not a threat");
        System.out.println("i am thread 2 not a threat");
        System.out.println("i am thread 2 not a threat");
        System.out.println("i am thread 2 not a threat");
        System.out.println("i am thread 2 not a threat");
    }
}
public class mahadev {
    public static void main(String[] args) {
        MyThreadRunnable1 bullet1 = new MyThreadRunnable1();
        Thread gun1 = new Thread(bullet1);
        MyThreadRunnable2 bullet2 = new MyThreadRunnable2();
        Thread gun2 = new Thread(bullet2);

        gun1.start();
        gun2.start();
    }
}  */




/*
class MyThread1 extends Thread{
    @Override
    public void run(){
        int i = 0;
        while(i<400){
            System.out.println("My Cooking Thread is Running");
            System.out.println("I am happy!");
            i++;
        }
    }
}
class MyThread2 extends Thread{
    @Override
    public void run(){
        int i = 0;
        while(i<400){
            System.out.println("Thread 2 for Chatting with her");
            System.out.println("I am sad");
            i++;
        }
    }
}
public class mahadev {
    public static void main(String[] args) {       //400 times sometime chatting with her or sometime cooking
        MyThread1 t1 = new MyThread1();
        MyThread2 t2 = new MyThread2();
        t1.start();
        t2.start();
    }
}                    */


/*
//prove that you cannot access default property but can access protected property from the subClass
                                                               //I moved it to problem2 class because it is public and can be accessed from outside!
class Calculator{      //import folder.folderl1.folderl2.*;   //   class c1 extends problem2{
                                                              //       void problem2(){
    protected int proInt = 4;                                 //             system.out.println(proInt);
    int defInt = 41;                                          //              system.out.println(defInt):   ---give error
                                                              //       }
    public void calculate(int a, int b){                     //public class problem4 extends Calculator{
        System.out.println("Your result is:" + a+b);              //public class void main(String[] args){
    }                                                        //        System.out.println("I am main method!");
}                                                            //        c1 c = new c1()
                                                           // javac -d .problem2.java`   now again   javac problem4.java    so not print default
class ScCalculator{
    public void calculate(int a, int b){
        System.out.println("Your result is:" + Math.sin(a+b));     //in terminal-- javac -d .problem1.java   problem1 is class
    }                                                              // or java calc/problem1
}                                                                  //ans--- i am main method

class HyCalculator{
    public void calculate(int a, int b){
        System.out.println("Your result is:" + a+b);
        System.out.println("Your result is:" + Math.sin(a+b));


    }
}


public class mahadev{
    protected int proInt = 4;
    int defInt = 41;
    public static void main(String[] args) {
        System.out.println("I am main method");
    }
}                 */






//Create a package in class with three package levels folder,folderl1,folderl2
//package folder.folderl1.folderl2;
                  //for making folder in terminal use--- javac -d . problem2.java  ---create a folder in folder




/*
//create three class calculator, ScCalculator and HybridCalculator and group them into a package.
//package calc;

class Calculator{
    public void calculate(int a, int b){
        System.out.println("Your result is:" + a+b);
    }
}

class ScCalculator{
    public void calculate(int a, int b){
        System.out.println("Your result is:" + Math.sin(a+b));     //in terminal-- javac -d .problem1.java   problem1 is class
    }                                                              // or java calc/problem1
}                                                                  //ans--- i am main method

class HyCalculator{
    public void calculate(int a, int b){
        System.out.println("Your result is:" + a+b);
        System.out.println("Your result is:" + Math.sin(a+b));


    }
}


public class mahadev{
    public static void main(String[] args) {
        System.out.println("I am main method");
    }
}                 */




/*       //for subclasses & world
import codewithharry.gym;
class Using extends HarryGym{
    void meth2(){
        System.out.println(x);
        System.out.println(y);
        //System.out.println(z);
        // System.out.println(a);
    }
}
public class mahadev {
    public static void main(String[] args) {
        System.out.println("I am using the packages");
        Using c = new Using();
        c.meth2();
    }
}           */



/*
class C1{
    public int x=5;
    protected int y= 45;
    int z = 6;            //default(no.)
    private int a = 78;
    public void meth1(){
        System.out.println(x);  //5
        System.out.println(y);  //45
        System.out.println(z);  //6
        System.out.println(a);  //78
    }
}
public class mahadev {
    public static void main(String[] args) {
        C1 c = new C1();
       // c.meth1();               //-----for 1ques class
        System.out.println(c.x);  //5
        System.out.println(c.y);  //45
        System.out.println(c.z);  //6
        // System.out.println(c.a);   ----show error because private not print in same package
    }
}       */



/*
//you have to implement a library using java class "Library"
//methods: addBook, issueBook, returnBook, showAvailableBooks
//properties : array to store the available books,                       //ans not match like harry
//array to store the issued books

class Library{
    String[] books;
    int no_of_books;
    Library(){
        this.books = new String[100];
        this.no_of_books = 0;
    }
    void addBook(String book){
        this.books[no_of_books] = book;
        no_of_books++;
        System.out.println(book+ " has been added!");
    }
    void showAvailableBooks(){
        System.out.println("Available books are!");
        for(String book : this.books){
            if(book == null){
                continue;
            }
            System.out.println("*" + books);
        }

        }
        void issueBook(String book){
            for(int i=0;i<this.books.length;i++){
                if (this.books[i].equals(book)) {
                    System.out.println("the book has been issue!");
                    this.books[i] = null;
                    return;
                }
            }
            System.out.println("this book does not exist");

        }
        void returnBook(String book){
           addBook(book);
        }
}
public class Mahadev {
    public static void main(String[] args) {

        Library centralLibrary = new Library();
        centralLibrary.addBook("think and grow Rich");    //ans--think and grow has been added
        centralLibrary.addBook("Alorithm");
        centralLibrary.addBook("Java");
        centralLibrary.showAvailableBooks();

        centralLibrary.issueBook("Java");
        centralLibrary.showAvailableBooks();
        centralLibrary.returnBook("Java");
        centralLibrary.showAvailableBooks();
    }

}   //think and grow Rich has been added!
//Alorithm has been added!
//Java has been added!
//Available books are!
// *[Ljava.lang.String;@5b480cf  */