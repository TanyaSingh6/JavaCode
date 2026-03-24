package OOPS;




/*
//Overloading  //when int int is given exta match by compiler   //multiple method are doing job only name are same
class Calculator {
    public void add(int a , int b){
        System.out.println("int-int argument");         //int-int argument
    }
    public void add(float a, float b){
        System.out.println("float-float arguments");
    }
    public void add(double a, double b){
        System.out.println("double-double argument");
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(10,20);
        c.add(10.5f,20.5f); //float-float
        c.add(10.0,20.0);    //double-double

    }
}
//int-int argument
//float-float arguments
//double-double argument
*/

/*
//case1: Automatic type promotion in overloading

class Calculator
{
    public void add(int a){
        System.out.println("int argument");
    }
    public void add(float a){
        System.out.println("float arguments");
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add('a');   //first try to find char-->char,int            //int argument--ans  //compile so friendly with our pogram
        c.add(19L);  //long ---> long,float,double
//        c.add(10.5);  //double---->double //Ce: no suitable method found
    }
}
//int argument
//float arguments
*/


/*
//case 2: Ambigous method call compiler Time error
class Calculator
{
    public void add(int a,float b){
        System.out.println("int-float argument");
    }
    public void add(float a, int b){
        System.out.println("float-int arguments");
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        //   c.add(10, 20);   --error   //ambigous method found  --compiler   is confused whome go first int --float,  float-int ,  float-float--->type promotion';[=
        c.add(20.5f, 10);   //int - float method call
        c.add(10, 25.5f);    //float-int match available
    }
}
//float-int arguments
//int-float argument
*/


/*
class Sample {
    public void methodOne(String s) {
        System.out.println("String version...");
    }

    public void methodOne(Object o) {
        System.out.println("Object version...");
    }
}
public class Oops3{
    public static void main(String[] args) {


        Sample s = new Sample();
        s.methodOne("Khushi");   //String -->string exact match ho rha hai
        s.methodOne(new Object());  //Object--> object;
        s.methodOne(null);    //null---> reference type of data --> String(is a reference)--asa a child, Object(reference)as a father //compiler as a mother   //in which they go string or compiler

    }
}
//String version...
//Object version...
//String version...
*/


/* Case 4
class Sample {
    public void methodOne(String s) {
        System.out.println("String version...");
    }

    public void methodOne(StringBuffer o) {
        System.out.println("StringBuffer version...");
    }
    public void methodOne(Object o) {
        System.out.println("Object version...");
    }

}
public class Oops3 {
    public static void main(String[] args) {    // ----->both chil so give error
        Sample s = new Sample();
//        s.methodOne(new String("Khushi"));    //string
        s.methodOne(new StringBuffer("Khushi"));     //StringBuffer //error because string and stringbuffer both are child
        s.methodOne(null);
*/



/*
//Case 5: In case of methodOne , compiler will bind the method call based on the reference type but not on the runtime object.
class Animal{}
class Monkey extends Animal{

}
class AnimalApp{
    public void m1(Monkey m){
        System.out.println("Monkey version");
    }
    public void m1(Animal a){
        System.out.println("Animal version");

    }
}
public class Oops3 {
    public static void main(String[] args) {
        AnimalApp a = new AnimalApp();

        Monkey m  = new Monkey();
        a.m1(m);   //m(Monkey)---->Monkey version

        Animal animal = new Animal();
        a.m1(animal);   //animal--->animal version

        //Parent obj = new Child(); Valid
        Animal an = new Monkey();
        a.m1(an);      //an(Animal)---->Animal

    }
}
//        Monkey version
//        Animal version
//        Animal version
*/




/*  //Case -6
//Method Overloading : same argument type,but different argument count
class Calculator{
    public void add(int a, int b){
        System.out.println(a+b);
    }
    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
    public void add(int a, int b, int c,int d){
        System.out.println(a+b+c+d);
    }
    public void add(int a, int b, int c, int d, int e){
        System.out.println(a+b+c+d+e);
    }
}
class AdvancedCalculator{          //  in case of var-args all the data type shuld be in same data type you can call by passing arguments 0 to n.
    //Var-Args
    public void add(int... args){
        int sum = 0;
        for(int data : args)
        {
            sum+=data;
        }
        System.out.println(sum);

    }
}

public class Oops3 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(10,20);
        c.add(10,20,30);
        c.add(10,20,30,40);
        c.add(10,20,30,40,50);
        System.out.println();

        AdvancedCalculator ac = new AdvancedCalculator();
        ac.add(10,20);
        ac.add(10,20,30);
        ac.add(10,20,30,40);
        ac.add(10,20,30,40,50);

    }
}
//30
//60
//100
//150
//
//30
//60
//100
//150
*/


/*
//Case-7
class Demo{
    //complier go through-- Exact Match : One Arguments
    public void methodOne(int i){
        System.out.println("General method");
    }
    //Var-Args : 0 to n
    public void methodOne(int... i){
        System.out.println("Var-Args method");
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Demo d1 =  new Demo();
        d1.methodOne();          //Var-Args
        d1.methodOne(10);     //General method --- exact match
        d1.methodOne(10,20);     //Var-Args method
    }
}
//Var-Args method
//General method
//Var-Args method
*/


/*
//Over Riding
class Parent
{
    public void property(){
        System.out.println("Land+Cash+Gold");
    }
    public void marry(){
        System.out.println("RelativeGirl");
    }
}
class Child extends Parent{
    public void marry(){          //--->Child is re-implement this is called overriding
        //Re-Implementation
        System.out.println("SomeOther Girl...");
    }
}
public class Oops3 {
    public static void main(String[] args) {
        //Parent Object
        Parent p1 = new Parent(); //when overriding happen method call excute not on the reference but on runtime object
        p1.property();
        p1.marry();

        //Child Object
        System.out.println();
        Child c1 = new Child();
        c1.property();
        c1.marry();

        System.out.println();
        //since in overrriding Child Object
        Parent p2 = new Child();
        p2.property();
        p2.marry();

//        Land+Cash+Gold  --answer
//        RelativeGirl
//
//        Land+Cash+Gold
//        SomeOther Girl...
//
//        Land+Cash+Gold
//        SomeOther Girl...

    }
}
*/


/*
class Plane
{
    public void takeOff(){
        System.out.println("Plane toopOff...");
    }
    public void fly(){
        System.out.println("Plane is flying...");
    }
    public void land(){
        System.out.println("Plane is landing...'");
    }
}

class PassengerPlane extends Plane{
    public void takeOff(){
        System.out.println("Passenger- Plane tookOff...");
    }
    public void fly(){
        System.out.println("Passenger-Plane is flying...");
    }
    public void land(){
        System.out.println("Passenger-Plane is landing...");
    }
}

class CargoPlane extends Plane{
    public void takeOff(){
        System.out.println("Cargo-Plane tookOf...");
    }
    public void fly(){
        System.out.println("Cargo-Plane is landing...");
    }
    public void land(){
        System.out.println("Cargo-Plane is landing...");
    }
}
class FighterPlane extends Plane
{                                                               //overriding methods
    public void takeOff(){
        System.out.println("Fighter-Plane tookOf...");
    }
    public void fly(){
        System.out.println("Fighter-Plane is landing...");
    }
    public void land(){
        System.out.println("Fighter-Plane is landing...");
    }
}

class Airport{               //for avoid duplication
    //TruePolymorphism
    public void allowPlane(Plane p){
        p.takeOff();
        p.fly();
        p.land();

        System.out.println();

    }
}
public class Oops3 {
    public static void main(String[] args) {
//        Plane p = null;
//        p= new PassengerPlane();
//        p.takeOff();
//        p.fly();
//        p.land();
//        System.out.println();

        PassengerPlane p  = new PassengerPlane();

//        p=new CargoPlane();
        CargoPlane c=new CargoPlane();
//        p.takeOff();
//        p.fly();
//        p.land();
//        System.out.println();

//        p= new FighterPlane();
        FighterPlane f= new FighterPlane();
//        p.takeOff();
//        p.fly();
//        p.land();
        Airport a =new Airport();
        a.allowPlane(p);
        a.allowPlane(c);
        a.allowPlane(f);
    }
}
//Passenger- Plane tookOff...
//Passenger-Plane is flying...
//Passenger-Plane is landing...
//
//Cargo-Plane tookOf...
//Cargo-Plane is landing...
//Cargo-Plane is landing...
//
//Fighter-Plane tookOf...
//Fighter-Plane is landing...
//Fighter-Plane is landing...
*/


/*
class Animal{
    public void eat(){
        System.out.println("Animal is Eating...");
    }
    public void sleep(){
        System.out.println("Animal is sleeping...");
    }
}
class Monkey extends Animal
{
    public void eat(){
        System.out.println("Monkey steals and eats...");
    }
    public void sleep(){
        System.out.println("Monkey is sleeping...");
    }

}
class Deer extends Animal{
    public void eat(){
        System.out.println("Deer graze and eats...");
    }
    public void sleep(){
        System.out.println("Deer is sleeping...");
    }

}
class Lion extends Animal{
    public void eat(){
        System.out.println("Lion hurts and eats...");
    }
    public void sleep(){
        System.out.println("Lion is sleeping...");
    }

}
class Forest{
    public void allowAnimal(Animal animal ){
        animal.eat();
        animal.sleep();
        System.out.println();
    }

}
public class Oops3 {
    public static void main(String[] args) {
        Forest f = new Forest();
        f.allowAnimal(new Monkey());
        f.allowAnimal(new Deer());
        f.allowAnimal(new Lion());
    }
}
//Monkey steals and eats...
//Monkey is sleeping...
//
//Deer graze and eats...
//Deer is sleeping...
//
//Lion hurts and eats...
//Lion is sleeping...
*/


/*
//Rules of overriding   object is always a parent class   //void and object are not related
class Parent{
    public Object methodOne(){
        return null;
    }
}
class Child extends Parent{
//    public void methodOne(){     //void so error  //in case of overriding we cannot change the retruntype of the method
//        System.out.println("Hello from child...");
//    }
    public String methodOne(){      //in case of overriding we cannot change the retruntype of the method
        System.out.println("Hello from child...");    //Hello from child...--ans
        return null;
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.methodOne();
    }
}
*/



/*
//PUBLIC AND PRIVATE
class Parent{
    public void methodOne(){                 //in case of public only public
        System.out.println("Hello from Parent class...");
    }
}
class Child extends Parent{
    public void methodOne(){         //in case of public only public  sonit run      ||if we do private in place of public it give error
        System.out.println("Hello from child class...");    //Hello from child...--ans
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.methodOne();
    }
}
*/


/*
//public, private, deafault, protected----> access modifier
class Parent{
//    protected void methodOne(){                 //in case of public or protected
void methodOne(){                        //deafult
        System.out.println("Hello from Parent class...");
    }
}
class Child extends Parent{
    public void methodOne(){         //in case of public or protected  so it run      ||if we do private in place of public it give error
        System.out.println("Hello from child class...");    //Hello from child class...--ans
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.methodOne();
    }
}
*/


/*
//Private
class Parent{
    //    protected void methodOne(){                 //in case of public or protected
    private void methodOne(){                        //deafult
        System.out.println("Hello from Parent class...");
    }
}
class Child extends Parent{
    private void methodOne(){         //in case of public or protected  so it run      ||if we do private in place of public it give error
        System.out.println("Hello from child class...");    //Hello from child class...--ans
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.methodOne();
    }
}
//methodOne() has private access in OOPS.Parent---error
*/


/*
//overriding output             //parent/final method cannot be overridden in child first
class Parent{
    public final void methodOne(){                        //deafult
        System.out.println("ParentClass:: methodOne()");
    }
}
class Child extends Parent{
    public void methodOne(){         //in case of public or protected  so it run      ||if we do private in place of public it give error
        System.out.println("ChildClass:: methodOne");    //Hello from child class...--ans
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.methodOne();
    }
}
//java: methodOne() in OOPS.Child cannot override methodOne() in OOPS.Parent  -- error
//overridden method is final
*/


/*
//Abstract --incomplete --mark paent class also abstract its rule //is one class is abstract then all class become abstract
abstract class Parent{
    public abstract void methodOne();              //is child not impleted how parents give          //deafult
}
class Child extends Parent{
    public void methodOne(){         //in case of public or protected  so it run      ||if we do private in place of public it give error
        System.out.println("ChildClass:: methodOne");    //Hello from child class...--ans
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.methodOne();
    }
}
//ChildClass:: methodOne--ans
*/


/*
//Exposing the set of services but hiding the internal implementation
abstract class Plane{                         //as a parents i not giving any implementation then make the method as a absract        //rule is if mark the one method abstract then we put the class as a abstract
    public abstract void takeOff();
    public abstract void fly();
    public abstract void land();
}
class CargoPlane extends Plane{
    public void takeOff(){
        System.out.println("CargoPlane tookOff..");

    }
    public void fly(){
        System.out.println("CargoPlane flying..");

    }
    public void land(){
        System.out.println("CargoPlane landing..");

    }

}
class PassengerPlane extends Plane{
    public void takeOff(){
        System.out.println("PassengerPlane tookOff..");

    }
    public void fly(){
        System.out.println("PassengerPlane flying..");

    }
    public void land(){
        System.out.println("CargoPlane landing..");

    }
}
class FighterPlane extends Plane{
    public void takeOff(){
        System.out.println("FighterPlane tookOff..");

    }
    public void fly(){
        System.out.println("FighterPlane flying..");

    }
    public void land(){
        System.out.println("FighterPlane is landing..");

    }
}
class Airport
{
    public void allowPlane(Plane ref){
        ref.takeOff();
        ref.fly();
        ref.land();
        System.out.println();
    }
}
public class Oops3 {
    public static void main(String[] args) {
 //       new Plane();      //OOPS.Plane is abstract; cannot be instantiated--error
  //      Plane plane = null;   //reference of an abstract class

        Airport a =new Airport();
        a.allowPlane(new PassengerPlane());
        a.allowPlane(new PassengerPlane());
        a.allowPlane(new CargoPlane());

    }
}
//PassengerPlane tookOff..
//PassengerPlane flying..
//CargoPlane landing..
//
//PassengerPlane tookOff..
//PassengerPlane flying..
//CargoPlane landing..
//
//CargoPlane tookOff..
//CargoPlane flying..
//CargoPlane landing..
*/


/*
//Exposing the set of services but hiding the internal implementation
//Super
class Person{
    String name;
    int age;
    float height;

    Person(String name,int age,float height){
        this.name = name;
        this.age = age;
        this.height = height;
    }
}
class Student extends Person
{
    int marks;
    float avg;

    Student(String name, int age, float height,int marks,float avg){
        //To call parameterised constructor of parent from child class
        super(name,age,height);
        this.marks = marks;
        this.avg = avg;

    }
    public void display(){
        System.out.println("Name is :: " + name);
        System.out.println("Age is : "+age);
        System.out.println("Height is :: "+ height);
        System.out.println("Marks is ::"+ marks);
        System.out.println("Avg is :: "+ avg);
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Student student = new Student("Khushi", 20, 5.3f, 100, 53.5f);
        student.display();
    }
}
//Name is :: Khushi
//Age is : 20
//Height is :: 5.3
//Marks is ::100
//Avg is :: 53.5
*/


/*  //Abstract Classes
abstract class Bird{
    public abstract void fly();
    public abstract void eat();

}
class Sparrow extends Bird{
    public void fly(){
        System.out.println("Sparrow fly @short height");
    }
    public void eat(){
        System.out.println("Sparrow eat grains...");
    }
}
//abstract class can contain : concrete, abstract methods
abstract class Eagle extends Bird{
    public void fly(){                                    //concrete method
        System.out.println("Eagly fly @very very height");
    }
    public abstract void eat();                              //abstract method
}
class SerpentEagle extends Eagle{
    public void eat(){
        System.out.println("Serpent eagel eats snakes...");
    }
}
class GoldenEagle extends Eagle{
    public void eat(){
        System.out.println("Golden eagel catches prey over the ocean...");
    }
}
class Crow extends Bird{
    public void fly(){
        System.out.println("Crow fly @medium height");
    }
    public void eat(){
        System.out.println("Crow eat grains...");
    }
}
class Sky{
    public void allowBird(Bird ref){
        ref.fly();
        ref.eat();
        System.out.println();
    }
}
public class Oops3 {
    public static void main(String[] args) {
        Sky sky = new Sky();
        sky.allowBird(new Sparrow());
        sky.allowBird(new SerpentEagle());
        sky.allowBird(new GoldenEagle());
        sky.allowBird(new Crow());

    }
}
//Sparrow fly @short height
//Sparrow eat grains...
//
//Eagly fly @very very height
//Serpent eagel eats snakes...
//
//Eagly fly @very very height
//Golden eagel catches prey over the ocean...
//
//Crow fly @medium height
//Crow eat grains...
*/


/*
abstract class Sample {

    //1. Bstract methods
    //2. concreate methods
    //3.if it doesnot contain abstract methods also we can mark the class as abstract.
}
public class Oops3{
    public static void main(String[] args){

    }
}
*/

/*
interface ICalculator {
    //public abstract
    void add(int a, int b);

    void sub(int a, int b);
}
interface IAdvancedCalculator{
    void mul(int a, int b);
    void div(int a, int b);
}
//abstract  class CalculatorImpl implements ICalculator      //since method is not abstract then it not a good pratice to abstract classes
class CalculatorImpl implements ICalculator,IAdvancedCalculator             //icalculator is a parent        //implements more than one interface also
{
    //ICalculator
    public void add(int a, int b){
        System.out.println("The sum is :: "+ (a+b));
    }
    public void sub(int a, int b){
        System.out.println("The diff is ::"+(a-b));
    }

    //IAdcancedCalculator
    public void mul(int a, int b){
        System.out.println("The mul is :: "+(a*b));
    }
    public void div(int a, int b){
        System.out.println("The div is ::"+(a/b));
    }
}
public class Oops3 {
    public static void main(String[] args) {
        //loose coupling : Polymorphism
        ICalculator calculator = new CalculatorImpl();             // ca..impl is abstract then error show
        calculator.add(10,20);
        calculator.sub(100,20);

        //loose coupling : Polymorphism
        IAdvancedCalculator advCalculator = new CalculatorImpl();
        advCalculator.mul(10,20);
        advCalculator.div(100,20);
    }
}
//The sum is :: 30
//The diff is ::80
//The mul is :: 200
//The div is ::5
*/


/*    //A class can implements any no of interface at a time.
interface ICalculator {
    //public abstract
    void add(int a, int b);

    void sub(int a, int b);
}
class CalculatorAdvanced{
    public void mul(int a, int b){
        System.out.println("The mul is :: "+(a*b));
    }
    public void div(int a, int b){
        System.out.println("The div is ::"+(a/b));
    }
}
//inheritance
//implementation

class CalculatorImpl extends CalculatorAdvanced implements ICalculator
{
    //ICalculator
    public void add(int a, int b){
        System.out.println("The sum is ::"+(a+b));
    }
    public void sub(int a, int b){
        System.out.println("The diff is :: "+(a-b));
    }
    //IAdvancedCalculator

}
public class Oops3 {
    public static void main(String[] args) {
        //loose coupling : Polymorphism
        CalculatorImpl calculator = new CalculatorImpl();
        calculator.add(10,20);
        calculator.sub(100,20);
        calculator.mul(10,20);
        calculator.div(100,20);
    }
}
//The sum is ::30
//The diff is :: 80
//The mul is :: 200
//The div is ::5
*/


/*
//An Interface can extend any no of Interface
interface ICalculator {
    //public abstract
    void add(int a, int b);

    void sub(int a, int b);
}
interface IAdvancedCalculator extends ICalculator{
    //public abstract
    void mul(int a, int b);
    void div(int a, int b);
}
//inheritance
//implementation

class CalculatorImpl  implements IAdvancedCalculator
{
    //ICalculator
    public void add(int a, int b){
        System.out.println("The sum is ::"+(a+b));
    }
    public void sub(int a, int b){
        System.out.println("The diff is :: "+(a-b));
    }
    public void mul(int a, int b){
        System.out.println("The mul is :: "+(a*b));
    }
    public void div(int a, int b){
        System.out.println("The div is ::"+(a/b));
    }
    //IAdvancedCalculator

}
public class Oops3 {
    public static void main(String[] args) {
        //loose coupling : Polymorphism
        IAdvancedCalculator calculator = new CalculatorImpl();
        calculator.add(10,20);
        calculator.sub(100,20);
        calculator.mul(10,20);
        calculator.div(100,20);
    }
}
//The sum is ::30
//The diff is :: 80
//The mul is :: 200
//The div is ::5
*/


interface IDemo{
    //public static final
    int x = 10;
}
public class Oops3 implements IDemo{
    public static void main(String[] args) {
        int x = 100; //local variable
        System.out.println(x);        //LOCAL VARIABLE HAS Higher piority
        System.out.println(IDemo.x);  //through interface name
        System.out.println(Oops3.x);        //BY PUBLIC CLASS
    }
}
//100
//10
//1




























