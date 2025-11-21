package  com.company;
/*
//Create an abstract class pen with methods write() and refill() as abstract methods  and create concrete class fountainPen with additional method ChangeNib()
//create a monkey with jump() and bite() methods create a class human which inherits this monkey class and implements BasicAnimal interface with eat() and step methods
abstract class Pen{
    abstract void write();
    abstract void refill();
}
class FountainPen extends Pen{
    void write(){
        System.out.println("write");
    }
    void refill(){
        System.out.println("refill");
    }
    void changeNib(){
        System.out.println("changing the nib");    //ans ---changing the nib
    }
}
class Monkey{
    void jump(){
        System.out.println("Jumping...");
    }
    void bite(){
        System.out.println("biting...");
    }
}
interface BasicAnimal{
    void eat();
    void sleep();
}
class Human extends Monkey implements BasicAnimal{
    void speak(){
        System.out.println("Hello sir!");
    }

    @Override
    public void eat() {
        System.out.println("eating");

    }

    @Override
    public void sleep() {
        System.out.println("sleeping");

    }
}
public class krishna{
    public static void main(String[] args) {
        //q1 ans
        FountainPen pen = new FountainPen();       //changing the nib ---ans
        pen.changeNib();

        //q2 ans
        Human harry = new Human();                //Sleeping ---ans
        harry.sleep();

        //q3
        Monkey m1 = new Human();
        m1.bite();
        m1.jump();
       //m1.speak();  ---cannot use speak method because the reference is monkey which does not have speak mathod

        BasicAnimal levish = new Human();
        //levish.speak();
        levish.eat();
        levish.sleep();

    }

}
*/


/*
interface MyCamera2 {
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("good morning");            //if default method logic is to long then we use deault method and put in private method and we can use
    }

    //   default void record4kVideo(){
//        System.out.println("Recording in 4k..");                    //default method use add if u not want break implementation
//    }
}

interface MyWifi2 {
    String[] getNetworks();
    void connectToNetwork(String network);
}

class MyCellPhone2{

    void callNetwork(int phoneNumber){
        System.out.println("calling" + phoneNumber);
    }
    void pickCall(){
        System.out.println("Connecting..");
    }

}
class MySmartPhone2 extends MyCellPhone2 implements MyWifi2, MyCamera2{
    public void takeSnap() {
        System.out.println("Taking snap");
    }
    public void recordVideo() {
        System.out.println("taking");
    }
    public void record4kVideo() {
        System.out.println("taking snap and recording in 4k");
    }
    public String[] getNetworks(){
        System.out.println("Getting List a Network");
        String[] networkList = {"Harry", "Aryan", "Khushi"};
        return networkList;
    }
    public void connectToNetwork(String network) {
        System.out.println("Connecting to" + network);
    }
    public void samplMeth() {
        System.out.println("meth");
    }
}

public class krishna{
    public static void main(String[] args){
        MyCamera2 cam1 = new MySmartPhone2();   //this is a  smartphone use as a camera
        //cam1.getNetworks()   ---error
        //cam1.sampleMeth();  ---not allow use only camera
        cam1.recordVideo();

        MySmartPhone2 s = new MySmartPhone2();
        s.samplMeth();
        s.recordVideo();
        s.getNetworks();
        s.callNetwork(9799797);
    }

}              */
//taking  ---ans
// meth
//taking
//Getting List a Network
//calling9799797





/*
interface sampleInterface{
    void meth1();
    void meth2();
}                                        //interface extend another interface
interface childSampleInterface{          //interface use as a inheritance but we cannot make a class from extends interface
    void meth3();
    void meth4();
}
class MySampleClass implements childSampleInterface{            //  came error due to inhertance of meth1 and meth2 so we have to derive this to also
    public void meth1(){
        System.out.println("meth1");
    }
    public void meth2(){
        System.out.println("meth2");
    }
    public void meth3(){
        System.out.println("meth3");
    }
    public void meth4(){
        System.out.println("meth4");
    }
}
public class krishna {
    public static void main(String[] args) {
        MySampleClass obj = new MySampleClass();
        obj.meth1();                           //meth1
        obj.meth2();                           //meth2
        obj.meth3();                           //meth3
        obj.meth4();                           //meth4

    }

}                 */



/*
//default mathod & interface example
interface MyCamera {
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("good morning");            //if default method logic is to long then we use deault method and put in private method and we can use

    }
 //   default void record4kVideo(){
//        System.out.println("Recording in 4k..");                    //default method use add if u not want break implementation
//    }
}

interface MyWifi {
    String[] getNetworks();
    void connectToNetwork(String network);
}

class MyCellPhone{
    
    void callNetwork(int phoneNumber){
        System.out.println("calling" + phoneNumber);
    }
    void pickCall(){
        System.out.println("Connecting..");
    }

}
class MySmartPhone extends MyCellPhone implements MyWifi, MyCamera{
       public void takeSnap() {
           System.out.println("Taking snap");
       }
    public void recordVideo() {
        System.out.println("taking");
    }
    public void record4kVideo() {
        System.out.println("taking snap and recording in 4k");
    }
    public String[] getNetworks(){
        System.out.println("Getting List a Network");
        String[] networkList = {"Harry", "Aryan", "Khushi"};
        return networkList;
        }
        public void connectToNetwork(String network) {
            System.out.println("Connecting to" + network);
        }
}

public class krishna{
    public static void main(String[] args){
        MySmartPhone ms = new MySmartPhone();
        ms.record4kVideo();
        //   ms.greet();  ---error                      directly not access in private method
        String[] ar = ms.getNetworks();
        for(String item: ar){
            System.out.println(item);
        }
    }
                                                                                         // Getting List a Network
                                                                                         //   Harry
                                                                                         //     Aryan
                                                                                         //  Khushi

}  */





/*
interface Bicycle {
    int a = 45;
    void applyBrake(int decrement);
    void speedUp(int increment);

//}
//interface HornBicycle{
  //  int a = 45;
  //  void blowHornk(int decrement);
   // void speedUp(int increment);
}                                                                                        //Applying brake-----answer
interface HornBicycle {                                                                  //45
    void blowHornk3g();                                                                  // kabhi khushi kabhi gam
    void blowHornmhn();                                                                 // main hoon na
}

class AvonCycle implements Bicycle{
    void blowHorn(){
        System.out.println("Pee Pee Poo Poo");
    }
    public void applyBrake(int decrement){
        System.out.println("Applying Brake");
    }
    public void speedUp(int increment){
        System.out.println("Applying SpeedUp");
    }
    public void blowHornk3g(){
        System.out.println("Kabhi Khushi Kabhi Gam pee pee pee pee");
    }
    public void blowHornmhn(){
        System.out.println("MAIN HOON NA po po po po");
    }



}

public class krishna{
    public static void main(String[] args) {
        AvonCycle cycleHarry = new AvonCycle();
        cycleHarry.applyBrake(1);
        //You can create properties in Interfaces
        System.out.println(cycleHarry.a);
        //You can not modiefy the properties in Interface as they are final
        //cycleHarry.a = 454;
        //System.out.println(cycleHarry.a);

        //Applying Brake---ans1
        //45
        //45

        cycleHarry.blowHornk3g();
        cycleHarry.blowHornmhn();

    }
}                            */



/*    Chapter11
abstract class Parent2{
    public Parent2(){
        System.out.println("Mai base2 ka constructor hoon");
    }
    public void sayHello(){
        System.out.println("Hello");
    }
    abstract public void great();
    abstract public void greet2();
}
class Child2 extends Parent2{

    public void greet() {
        System.out.println("Good morning");
    }
    @Override
    public void greet2(){
        System.out.println("Good aternoon");
    }
}

abstract class Child3 extends Parent2 {
    public void th() {
        System.out.println("I am good");
    }
}

public class krishan{
    public static void main(String[] args){
      //  Parent2 p = new Parent2(); ---error
        Child2 c = new Child2();
        //Child3 c3 = new Child3(); --error

    }

}                        */





/*//Create a circle  and use  inheritance to create another another class cylinder from it.
class Circle{
    public int radius;
    Circle (){
        System.out.println("I am a non param of circle");
    }

    Circle(int r){                                                                   //by super call
        System.out.println("I am circle parameterised constructor");
        this.radius = r;
    }


    public double area(){
        return Math.PI*this.radius*this.radius;
    }
}
class Cylinder1 extends Circle{
    public int height;
    Cylinder1(int r, int h){
        super(r);
        System.out.println("I am cylinder parameterized constructor");
        this.height = h;
    }


    public double volume(){
        return Math.PI*this.radius*this.radius*this.radius;
    }
}
public class krishna{
    public static void main(String[] args) {
       Cylinder1 obj = new Cylinder1(12,4);     //I am circle parameterised constructor   I am cylinder parameterized constructor
       // Circle objC = new Circle(12);   //ans-- I am circle parameterised constructor

    }

}            */




/*
import java.util.Random;
import java.util.Scanner;

class Game{                                  //create a game
    public int number;
    public int inputNumber;
    public int noOfGuesses = 0;

    public int getNoOfGuesses() {
        return noOfGuesses;
    }

    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }

    Game() {
        Random rand = new Random();
        this.number = rand.nextInt(100);
    }
    void takeUserInput() {
        System.out.println("Guess the number");
        Scanner sc =  new Scanner(System.in);
        inputNumber = sc.nextInt();


    }
    boolean isCorrectNumber(){
        if(inputNumber==number) {
            noOfGuesses++;
            System.out.format("yes you guessed it right, it was %d\nYou guessed it is %d attempts" ,number,noOfGuesses);
            return true;
        }
        else if(inputNumber<number) {
            System.out.println("too low..");
        }
        else if(inputNumber>number) {
            System.out.println("too high..");
        }
        return false;
        }
                                    //  Guess the number
                                    //  2
                                   //too low..
                                   //  false
    }

public class krishna{
    public static void main(String[] args) {
        Game g = new Game();
        boolean b=false;
        while(!b) {
            g.takeUserInput();
            b = g.isCorrectNumber();
            System.out.println(b);
        }

    }
}        */

//  DYNAMIC METHOD DISPATCH   means method decide which method run during runtime
/*  run time poly ofisome    ---means obj creation during ru time   // dynamic method dispatch
class Phone{
    public void greet(){
        System.out.println("Good Morning");
    }
    public void on(){
        System.out.println("Turning on phone");
    }
}

class SmartPhone extends Phone {
    public void swagat() {
        System.out.println("Aapka swagat hai");
    }

    public void on(){          //name ke jagah on use karenge
        System.out.println("Turning on SmartPhone..");
    }
}

public class krishna{
    public static void main(String[] args) {                                                             //answer-- my name is java
      //  Phone obj = new Phone();                 //Allowed
      //  SmartPhone smobj = new SmartPhone ();     //Allowed
      //  obj .name();

        Phone obj = new SmartPhone();             //  super class reference object is euqal to sub class object then allowed
     // SmartPhone obj2 = new Phone();     //not allowed  but sub class reference not equal to super class object
        obj.greet();              //good morning          |  answer
        obj.on();                 //turning on smartphone |  answer  //OBJECT ON not reference run  this is called a dynamic method dispatch  and this is helput in run time polymeriphisom  because object creation during runtime
    }
}         */





/*
//Method Overriding   when the arguments list is same
class A{
    public int a;
    public int harry(){
        return 4;
    }
    public void meth2(){
        System.out.println("I am method 2 of class A");
    }

}
class B extends A{
    @Override    //-->in a notation which show that method is override
    public void meth2(){                 //this is called a method overiding
        System.out.println("I am method 2 of class B");
    }
    public void meth3(){
        System.out.println("I am method 3 of class B");
    }
}
public class krishna {
    public static void main(String[] args) {
        A a = new A();
        a.meth2();

        B b = new B();
        b.meth2();
    }
}
//I am method 2 of class A
//I am method 2 of class B
*/





/* //THIS AND SUPER KEYWORD  //super used to refer immediate parent class object
class EkClass{
    int a;

    public int getA() {
        return a;
    }

    EkClass(int v){                           //if in place of 'a' we do v   so this help
        this.a = v;   //this.a=a      //IF IN METHODS VARIABLE NAME IS SAME THEN YOU CAN REFER BY THE USE OF THE this keyword  //e not available in class but this  is a refence which is available in the class
    }

    public int returnone(){
        return 1;

    }
}
class DoClass extends EkClass{
    DoClass(int c){            //this give error when we make object we have to call default constructor that not available   so by the use of super key we say that we not to call deafault constructor rather call to a constructor which take arguments
        super(c);
        System.out.println("i am constructor");
    }
}
public class krishna{
    public static void main(String[] args) {                        //i am constructor
        EkClass e = new EkClass(65);                            //65
        DoClass d = new DoClass(5);
        System.out.println(e.getA());

    }
}               */




/*

//SUPER  Constructor in Inheritance
//super(0) given then its call base arguments constructor
class Base1 {
    Base1(){
        System.out.println(" I am a constactor");
    }
    Base1(int a ){
        System.out.println("i am a overloaded constactor with value of a as:"+ x);
    }
     public int x;

     public int getX() {                  //not need to write here get and set
         return x;
     }

     public void setX(int x) {
         this.x = x;
     }
 }
 class Derived1 extends Base1{                                      // I am a constactor
    Derived1(){                                                     // i am a overloaded constactor with value of a as:0
        super(0);         //by use of super we can use base argument costructor 2 otherwise its call default constructor   //i am a derived class constactor
        System.out.println("i am a derived class constactor");
    }
    Derived1(int x, int y){
        super(x);            //means before excute Derived1 it call so its call base class(x)
        System.out.println("i am an overloaded constructor of derived with value of b as: + y");
    }
    public int y;

    public int getY(){
        return y;

    }
    public void setY(int y){
        this.y = y;
    }
 }
class ChildOfDerived extends Derived1{
    ChildOfDerived(){
        System.out.println("i am a child of derived constructor");
    }
    ChildOfDerived(int x, int y, int z){
        super(x, y);
        System.out.println("i am an overloaded constructor of derived with value of z as: + z");
    }

}
 public class krishna{                          // I am a constructor
     public static void main(String[] args) {
         Base1 b = new Base1();
      //   Derived1 d = new Derived1();  //if derived have not its constructor then it is call automatically base constructor & if derived have constructor then both run  AND first call base call than call Dervied class constructor
         Derived1 d = new Derived1(14,9);   //then it print i am overloaaded......of base and derived both value
       //  ChildOfDerived cd = new ChildOfDerived();
         ChildOfDerived cd = new ChildOfDerived(12,13, 15);
     }
 }
//I am a constactor
//i am a overloaded constactor with value of a as:0
//i am an overloaded constructor of derived with value of b as: + y
//i am a overloaded constactor with value of a as:0         // child1 wala answer
//i am a derived class constactor
//i am a child of derived constructor

//I am a constactor
//i am a overloaded constactor with value of a as:0
//i am an overloaded constructor of derived with value of b as: + y
//i am a overloaded constactor with value of a as:0                       //child second wala answer
//i am an overloaded constructor of derived with value of b as: + y
//i am an overloaded constructor of derived with value of z as: + z

*/




/*
//Inheritance
class Base{
    int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void printMe(){
        System.out.println("I am a constructor");
    }
}
class Derived extends Base{
    int y;

    public int getY(){
        return y;
    }
    public void setY(int y){
        this.y = y;
    }
}
public class krishna{
    public static void main(String[] args) {   //I am setting x now
        //Creating an object if base class       //4
        Base b = new Base();
        b.setX(4);                 //if we use setY not work because y in not pesent in base                   //4
        System.out.println(b.getX());                                                            //0

        //Creating an object of derived class
        Derived d = new Derived();
        b.setX(43);  //but we use y in derived because it present
        System.out.println(d.getX());

    }
}             */



/*
//overload constructor use to initialize a rectangle pf length 4 and bradth 5 for using custom parameters.
class Rectangle {
    private int length;
    private int breadth;
    public Rectangle() {
        this.length = 4;
        this.breadth = 5;
    }
    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    public int getLength() {
        return length;
    }
    public int getBreadth() {
        return breadth;
    }

}

    public class krishna{
        public static void main(String[] args) {
            Rectangle r = new Rectangle();
            System.out.println(r.getLength());          //4
            System.out.println(r.getBreadth());         //5
        }
    }  */






/*
//CREATE a class cylinder and use getters and setters to set its radius and height.
//surface area of cylinder and volume
class Cylinder {
    private int radius;     //can we made geeter and setter for every id so constructor work
    private int height;

    public int getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }
    public int getHeight() {
        return height;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public double surfaceArea() {
        return 2 * 3.142 * radius * radius * 2 * 3.142 * radius * height;
    }
    public double volume() {
        return 3.142 * radius * radius * height;
    }
}

public class krishna{
    public static void main(String[] args) {
      //or Cylinder myCylinder = new Cyclinder(9, 12);....so no need to right 12, 9 line
         Cylinder myCylinder = new Cylinder();
        myCylinder.setHeight(12);                 //12
        int h = myCylinder.getHeight();           //9
        System.out.println(h);                   //345446.762688
        myCylinder.setRadius(9);                 //3054.024
        System.out.println(myCylinder.getRadius());
        System.out.println(myCylinder.surfaceArea());
        System.out.println(myCylinder.volume());
     }          */



//create a class Game, which allows a user to play "guess the number game once"




/*
//Constructor
class MyMainEmployee {
    private int id;
    private String name;

    public MyMainEmployee(){          //--->constructor automatically invoke  when we not give get set value
        id = 45;                 //automatically work       //overloading
        name = "Your-Name-Here";       //if we mot pass anything then its run this method

    public MyMainEmployee(String myName, int myId){        //----> overloading3  //same name se function bana skte hai    //Arguments pass
        id = myId;                 //automatically work
        name = "myName";

    public MyMainEmployee(String myName){
        name = myName;
    }
    public String getName() {
        return name;
    }
    public void setName(String n) {
        this.name = n;
    }
    public void setId(int i) {
        this.id = i;
    }
    public int getId() {
        return id;
    }
}
public class krishna {
    public static void main(String[] args) {
//    MyMainEmployee harry = new MyMainEmployee);

        MyMainEmployee harry = new MyMainEmployee("CodeWithHarry", 12);  //arguments give     //it use constructor of same name of class

//        harry.setName("CodeWithEmployee");  //if we comment this two line then also its automatically give answer with the help of upper by constructure
//        harry.setId(34);                      //    //12    //every time we do get set than we use use constructor
        System.out.println(harry.getId());        //CodeWithHarry
        System.out.println(harry.getName());
    }
}
                                                // 34
                                              //CodeWithEmployee           */


/*
//Private modifier or getter and setter
class MyMainEmployee {
    private int id;
    private String name;
    public MyMainEmployee(){
        id = 45;                 //automatically work
        name = "Your-Name-Here";
    }
    public String getName() {
        return name;
    }
    public void setName(String n) {
        this.name = n;         //if you want that some one name is not integer so you can use private
    }
    public void setId(int i) {
        this.id = i;
    }
    public int getId() {
        return id;
    }
}
public class krishna {
    public static void main(String[] args) {
        MyMainEmployee harry = new MyMainEmployee();
        //harry.id
        //harry.name    -->  you not directly acsses private modifier
        harry.setName("CodeWithEmployee");  //if we comment this two line then also its automatically give answer with the help of upper by constructure
        harry.setId(34);                      //    //34
        System.out.println(harry.getId());        //CodeWithHarry
        System.out.println(harry.getName());
    }
}      */





/*
//Game of paper, scissor,rock
import java.util.Random;
import java.util.Scanner;

public class krishna {
    public static void main(String[] args) {
        //0 for rock
        //1 for paper
        //2 for scissor

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 0 for Rock, 1 for Paper, 2 for Scissor ");
        int userInput = sc.nextInt();

        Random random = new Random();
        int computerInput = random.nextInt(3);

        if (userInput == computerInput) {
            System.out.println("Draw");
        } else if (userInput == 0 && computerInput == 2 || userInput == 1 && computerInput == 0 || userInput == 2 && computerInput == 1) {
            System.out.println("you win!");
        } else {
            System.out.println("Computer Win!");
        }
        System.out.println("Computer choice:" + computerInput);
        if(computerInput==0) {
            System.out.println("Computer choice: Rock");
        }
        else if(computerInput==1) {
            System.out.println("Computer choice: Paper");
        }
        else if(computerInput==3){
            System.out.println("Computer choice:Scissor");
        }
    }
}         */



/*         //name...only by also write
    }
    public void setId(int i) {
        this.id = i;
    }
    public int getId(){
        return id;
    }
}
public class krishna{
    public static void main(String[] args){
        MyEmployee harry = new MyEmployee();
       // harry.id = 45;
       // harry.name = "CodeWithHarry";...throws an error due to private access modifier  //we not directly access harry.name harry.id because we access by the method
        harry.setName("CodeWithHarry");          //private access by getter and setter
        System.out.println(harry.getName());         //CodeWithHarry
                                                     //234
        harry.setId(234);
        System.out.println(harry.getId());

    }
}
//CodeWithHarry
//234
*/



/*
import javax.imageio.stream.ImageInputStream;
//create a class tommy or  rockstar games cable of hitting , running and firing etc
class Tommy{
    public void hit(){
        System.out.println("Hitting the enemy");
    }
    public void run(){
        System.out.println("Running the enemy");
    }
    public void fire(){
        System.out.println("firing the enemy");
    }
}
public class krishna{
    public static void main(String[] args) {
        Tommy player1 = new Tommy();   //firing on the enemy
        player1.fire();                //Running from the enemy
        player1.run();                 //hitting the enemy
        player1.hit();
    }
}          */


/*
//class square its side calculating area , perimeter
class Square {
    int side;
    public int area() {
        return side * side;
    }
    public int perimeter() {
        return 4 * side;
    }
}
    public class krishna{
        public static void main(String[] args){
            Square sq = new Square();
            sq.side = 4;                       //16
            System.out.println(sq.area());     //16
            System.out.println(sq.perimeter());
        }
    }  */



/*
//create a class cellphone with methods to print "ringing ","vibrating.." etc

class CellPhone {
    public void ringing() {
        System.out.println("Ringing..");
    }
    public void vibrating() {
        System.out.println("Vibrating..");
    }
    public void callFriend() {
        System.out.println("call friend..");
    }
public class krishna {
    public static void main(String[] args) {
        CellPhone asus = new CellPhone();
        asus.callFriend();     //233
        asus.vibrating();      //CodeWithHarry
        asus.ringing();        //Calling Mukul..
    }                          //vibrating
    }                          //Ringing
}     */




/*
//salary(property)(int)
//getSalary(method returning int)  //class employee with following property
//name(property)(string)
//getName(method returning String)
//setName(method changing name)
class Employee{
    int salary;
    String name;

    public int getSalary() {
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){           //String name
        name = n;
    }
}
public class krishna{                            //233
    public static void main(String[] args) {    //codewithharry
        Employee harry = new Employee();
        harry.setName("CodeWithHarry");  // if we not print any name or this line its print null
        harry.salary = 233;
        System.out.println(harry.getName());
    }

}  */




/*
//oops   //creating a java class  //our first custom class
class Employee {    //Custom Class  //when we try to write public class give error in one class only one public clas in java file
       int id;                   //Attributes
       int salary;
       String name;

       public void printDetails() {                      //this is one methid
           System.out.println("My id is " + id);
           System.out.println(" and my name is " + name);

       }

       public int getSalary() {
           return salary;
       }
}

public class krishna {
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Employee harry = new Employee();     //instantiating a new Employee Object
 //       System.out.println(harry.id);
        Employee john = new Employee(); //instantiating a new Employee Object

        //Setting Attributes
       // harry.id = 12;
       // harry.salary = 34;
       // harry.name = "CodeWithHarry";
       // john.id = 17;
       // john.salary = 12;
       // john.name = "John SA";

        //printing the attributes
       // sout(harry.id);


        harry.printDetails();
        john.printDetails();
        int salary = john.getSalary();
        System.out.println(salary);

      //  This is our custom class
      //  My id is 12
      //  and my name is CodeWithHarry
      //  My id is 17
      //  and my name is John SA

    }
}
*/



/*
public class krishna {
    static int logic(int x, int y){  //agr static hai to static ko call kr sakte ho nhi to ..int ...pr object banana padega  when staic then class se hi ssociate ho jayega na ki obj se
        int z;
        if(x>y){
            z = x+y;
        }
        else{
            z = (x+y)*5;
        }
        return z;
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        int c;
        c =logic(a,b);
        //Method invocation using object creation
        int a1 = 2;
        int b1 = 1;
        int c1;
//        krishna obj = new krishna();    //by object
//        c1 =obj.logic(a1,b1);
        System.out.println(c);
        System.out.println(c1);
    }
}
*/