package OOPS;

/*

class Employee
{
    String name;
    int age;

    Employee(){
        System.out.println("Employee constructor called ");   //emp...print but what print in place of name and age it blank and null value given
    }
    public void disp(){
        System.out.println("Name is :: "+name);
        System.out.println("Age is ::"+ age);
    }
}
public class TestApp3 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.disp();

    }
}
//Employee constructor called
//Name is :: null
//Age is ::0
*/

/*
//Local variable
class Calculator{
    public void add(int a, int b)
    {
        int result = a+b;
        System.out.println("The sum is :: "+ result);
    }
}
public class TestApp3 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(10,20);        //The sum is :: 30
    }
}
*/


/*
//Static Variable
class LoanApp{
    static float rateOfInterest = 9.5f;

}
public class TestApp3 {
    public static void main(String[] args)
    {
        System.out.println(LoanApp.rateOfInterest);    //9.5

    }
}
*/


/*
class Student3{
    //instance variable
    String name;
    int age;

    //constructor
    Student3(String name, int age){
        this.name = name;      //if we remove this not refer the instance variable always refer the local varaible   --then answer is null and deafault value this use for the refer the current object data
        this.age = age;
    }

    //instance method
    public void disp(){
        System.out.println("Name is :: "+name);
        System.out.println("Age is ::" + age);
    }

}
public class TestApp3{
    public static void main(String[] args) {
        Student3 std1 = new Student3("khushi",21);
        std1.disp();

        System.out.println();
        Student3 std2 = new Student3("Tanya",37);
        std2.disp();

    }
}
//Name is :: khushi
//Age is ::21
//
//Name is :: Tanya
//Age is ::37
*/


