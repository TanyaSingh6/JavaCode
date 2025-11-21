
/*
import java.lang.reflect.Array;
import java.util.*;

public class helloworld {
    public static void main(String[] args) {
       ArrayList<Integer> l1 = new ArrayList<>();
       ArrayList<Integer> l2 = new ArrayList<>(5);
       l1.add(15);
       l1.add(18);
       l1.add(19);

       l1.add(6);
       l1.add(7);
       l1.add(4);
       l1.add(6);
       l1.add(0,5);
       l1.add(0,1);
       l1.addAll(l2);
       l1.clear();
        System.out.println(l1.contains(27));
        System.out.println(l1.indexOf(159));
        l1.clear();
       for (int i=0;i<l1.size();i++){
           System.out.println(l1.get(i));
           System.out.println(", ");
       }

    }
}
*/


/*
public class helloworld {
    static void pattern1(int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<i+1;j++){      //*
                System.out.println("*"); //**
            }                           //***
            System.out.println();       //****
        }
    }
    static void pattern1_rec(int n){
        if(n>0){
            pattern1_rec(n-1);
            for(int i=0; i<n; i++) {
                System.out.println("*");
            }
            System.out.println();
        }          //STAR PRINT BY RECURSION
    }
    public static void main(String[] args) {
        pattern1(9);
    }   */



    /* //Fibonacci Series
    static int fib(int n){
        if(n==1) {                or//if(n==1 || n==2){
            return 0;              //return n-1;
        }
        else if(n==2) {
            return 1;
        }
        else{
        return fib(n-1) + fib(n-2);
        }
    }    //fibonacci series 0, 1, 1, 2, 3, 5, 8, 13, 21, 34

    public static void main(String[] args) {
        int result = fib(7);        //8
        System.out.println(result);
    } */


    /*
    //Write a program using functions to print the following Pattern:
    static int sumRect(int n){
        //base condition
        if(n==1){
            return 1;
        }
        return n + sumRect(n-1);
    }
    public static void main(String[] args) {
        int c = sumRect(4);   //10
        System.out.println(c);
    }  */


    /*
    static void patter1(int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<i+1;j++){      //*
                System.out.println("*"); //**
            }                           //***
            System.out.println();       //****
            }
    }
    public static void main(String[] args) {
        patter1(4);
    }  */



    /*
    static void multiplication(int n){
        for(int i=1; i<=10; i++){
            System.out.format("%d x %d = %d\n", n, i, n*i);
        }
    }
    public static void main(String[] args) {
        multiplication(7);       //7 table
    } */




    /*
//iterative factorial
static int factorial(int n) {
    if (n == 0 || n == 1) {
        return 1;
    } else{
        return n * factorial(n - 1);
    }

    }
    static int factorial_iterative(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            int product = 1;
            for (int i = 1; i <= n; i++) {   //loop from 1 to n
                product *= i;

            }
            return product;

        }
    }
    public static void main(String[] args){
        int x=4;              //n*n-1....
    System.out.println("the value of factorial x is: " + factorial(x));
    System.out.println("the value of factorial iterative x is: " + factorial_iterative(x));

      //  the value of factorial x is: 24.....answer
      //  the value of factorial x is: 24
}   */



//Recursion in java
    /*
    static int factorial( int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
        public static void main(String[] args){
            int n = 4;                               //24   //int place of n we can also use x variable means not related tp upper n
            System.out.println("the value of factorial n is:" + factorial(n));
        }

    }
     */



    /*
    //Variable Argument (varags tutorial)
    static int sum(int a, int b) {
        return a + b;
    }
//    static int sum(int a, int b, int c) {       //no need to write that much of method
//        return a + b+ c;
//    }

    static int sum(int...arr){       //(int x , int...arr) then compulsory to give sum(x),etc     //Available as a int[] arr;         //all argument s print in arr
        int result=0;      // if argument is compalsary then print int result = 1    //result = x;
        for(int a: arr){
            result += a;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("welcome to varags tutorial");
        System.out.println("the sum of 4 and 5 is:" + sum(4,5));        //;p
        System.out.println("the sum of 4,3 and 5 is:" + sum(4, 3, 5));
        //system.out.println("the sum of nothing is:" + sum());  ....0 answer

    }
}
                                                           //welcome to varags tutorial
                                                           //the sum of 4 and 5 is:9   ...answer
                                                           //the sum of 4,3 and 5 is:15
     */





    /*
    //method overloading            //name same like foo but work different different
    static void foo() {
        System.out.println("good morning bro!");
    }

    static void foo(int a) {
        System.out.println("good morning" + a + "bro!");
    }
    static int foo(int a) {         //this is not a overloading and give error
       System.out.println("good morning" + a + "bro!");
    }
     static void foo(int a, int b){
        System.out.println("good morning" + a + "bro!");
        system.out.println("good morning" + b + "bro!");

    public static void main(String[] args) {
        foo();                  //good morning bro!
        foo(3000);           //good morning 3000 bro!
        foo(3000,4000);      //good morning 4000 bro!  //arguments are actual means actual value hai8
                             //good morning 4000 bro!

    }
}   */



        /*
    }
        a = 98;         //the value of x after running change is- 45 ..no change
        static void change2(int [] arr) {
        arr[0] = 98;      //tha value of x after running change is: 98
    }
    public static void main(String[] args){
        //case 1: Changing the Integer
        //int x = 45;
        //System.out.println("the value of x after running change is: "+ x);

        //case2: Changing the Array
        int [] marks = {52, 73, 77, 89, 98, 94};
        change2(marks);
        System.out.println("the value of x after running change is:" + marks[0]);    //change by reference
    }
} */




    /*
    static void tellJoke(){
        System.out.println("I invented a new word!\n"+ "Plagiarism");
    }
                                                            // I invented a new word!
                                                            // Plagiarism.....answer
    public static void main(String[] args){
        tellJoke();

    }
}   */





    /*
    static int logic (int x, int y) {      // or int logic(int x, int y){
        int z;
        if (x > y) {
            z = x + y;
        } else {
            z = (x + y) * 5;
        }
        x =566;  //isse koi change nhi hoga x ki value same hi hoga kyu ki ye copy hai
        return z;
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        int c;
        
        //method invocation using object creation          all object have there own copy
        //helloworld obj = new helloworld();
        //c = obj.logic(a,b);
        c = logic(a, b);
        System.out.println(a + " "+b);      //5 7
        int a1 = 5;                         //60
        int b1 = 1;                         //6
        int c1;
        c1 = logic(a1, b1);
        System.out.println(c);
        System.out.println(c1);
    }
}       */






        /*
        boolean isSorted = true;
        int [] arr = {1, 2100, 3, 455, 5, 34, 67};   //7 is not present so we take arr.length-1
        for(int i=0;i<arr.length-1;i++){
            isSorted = false;
            break;
        }
    }
    if(isSorted) {    //The array is not sorted
        System.out.println("the array is sorted");
    }

    }  */




        /*
        int [] arr = {1, 21, 3, 455, 5, 34, 67};
        int max = 0;
        for(int e: arr){    //the maximum element in this array is:455
            if(e>max){
                max =e;
            }
        }
        System.out.println("the maximum element in this array is:"+max);
        //or
        System.out.println(Integer.MIN_VALUE);  //2147483647  //Min array of java program
        System.out.println(Integer.MAX_VALUE);  //-2147483648 //Max array of java program
    }

    }
    */




        /*                                           //swap questions
        int[] arr = {1, 2, 3, 4, 5, 6};
        int l = arr.length;
        int n = Math.floorDiv(l, 2);       //6
        int temp;                          //5
                                           //4
        for(int i=0; i<n; i++){            //3
            //swap a[i] and a[l-1-i]       //2
            // |3| |4| ||                  //1
            temp = arr[i];
            arr[i] = arr[l-i-1];
            arr[l-i-1] = temp;

        }
        for(int element: arr){
            System.out.println(element+" ");  //6 5 4 3 2 1
        }

    }
}
*/




        /*

    }
    int[][] mat1 = {{1, 2, 3},
                        {4, 5, 6}};     //two matices of size 2*3
    int[][] mat2 = {{2, 6, 13},
                        {3, 7, 1}};
    int[][] result = {{0, 0, 0},
                          {0, 0, 0}};
    for (int i=0; i<mat1[i].length; i++) {  //row number of times
        for (int j=0; j<mat1[i].length; j++) { //column number of times
                System.out.format("Setting value for i=%d and j=%d\n", i, j);
                result[i][j] = mat1[i][j] + mat2[i][j];

        }
     }
     //printing the elements of a 2d array
     for (int i=0; i<mat1[i].length; i++) {  //row number of times
        for (int j=0; j<mat1[i].length; j++) { //column number of times
                System.out.print(result[i][j] + " ");
                result[i][j] = mat1[i][j] + mat2[i][j];
         }
         system.out.println("");  //peint a new line
      }


        //answer..Setting value for i=0 and j=0
        //Setting value for i=0 and j=1
        //Setting value for i=0 and j=2
        //Setting value for i=1 and j=0
        //Setting value for i=1 and j=1
        //Setting value for i=1 and j=2
         // 3 8 16
         //7 12 7
        }
    }
    +, 67.8f, 63.4f, 99.2f, 100.0f};
//        float sum = 0;
//        for (float element : marks) {       //the value of sum is 376.09998
//            sum = sum + element;
//            // create a array of 5 floats and calculate sum
        //for avg
     //system.out.println("the value of average marks is" + sum/marks.length);
//        }
//        System.out.println("the value of sum is " + sum);
//
//
//    }
//}



//        int[] marks;
//        int[][] flats;
//        flats = new int[2][3];
//        flats[0][0] = 101;
//        flats[0][1] = 102;
//        flats[0][2] = 103;
//        flats[1][0] = 201;
//        flats[1][1] = 202;
//        flats[1][2] = 203;
//
//        System.out.println("printing a 2d array using for loop");
//        for(int i = 0; i<flats.length;i++) {
//            for(int j=0;i<flats[i].length;j++) {    //101 102 103
//                System.out.print(flats[i][j]);      //201 202 203
//                System.out.println(" ");
//            }
//            System.out.println("\n");
//        }
//    }
//}



//String [] students = {"khushi", "Aaryan", "Tanya", "Abhi", "Shahrukh"};
//System.out.println(students.length);
//System.out.println(students[2]);




//        int [] marks = {98.5f, 45.5f, 79.5f, 99.5f, 88.5f};
// //       float [] marks = { 98.5f,45.5f,79.5f,99.5f,80.5f};   //5
//                                                             //98.5
//        System.out.println(marks.length);     //or...for(int i=0;i<marks.length;i++){
//        System.out.println(marks[0]);             //system.out.println(marks[i]);
//                                              //or for reverse...for(int i=marks.length -1;i>=0;i--){
//                                             // system.out.println(marks[i]);
// another way of use of for loop   ----    //for(int element:marks){
                                            // system.out.println(element);
//    }
//    }




//        int [] marks = new int[5];
//        marks[0] = 100;     //array indices start from 0 and goes till (n-1) where n is the size of the array
//        marks[1] = 60;
//        marks[3] = 70;
//        marks[4] = 86;
//        System.out.println(marks[4]);   //86
//    }
//    }


//        int n = 8;
//        int sum = 0;          //440
//        for (int i = 1; i <= 10; i++){
//            sum += n*i;
//
//        }
//        System.out.println(sum);
//    }
//}


//        int n=5;                   //n*n-1*n-2.....answer 120
//        int i=1;
//        int factorial = 1;
//        while(i<=n) {
//            factorial *= i;
//            i++;
//        }
//        System.out.println(factorial);
//
//        }
//    }


//        int n = 10;                      // 10 table in reverse
//        for (int i =10; i >= 1; i--) {
//            System.out.printf("%d X %d = %d\n", n, i, n * i);
//        }
//    }
//}




//        int n = 5;                                           //5 table print
//        for (int i=1; i<=10; i++){
//            System.out.printf("%d X %d = %d\n", n, i, n*i);
//        }
//    }
//}




//        int sum =0;
//        int n=3;                            // sum of even numbers is:
//                                             // 6
//        for(int i=0;i<n; i++) {
//            sum = sum + (2*i);
//        }
//        System.out.println("sum of even numbers is: ");
//        System.out.println(sum);




//        int n = 4;
//        for (int i=n; i>0; i--){                    //****
//            for (int j=0; j<i; j++){                //***
//                System.out.println("*");            //**
//            }                                       //*
//            System.out.println("\n");
//        }
//    }
//}



//        int n = 8;
//        int sum = 0;
//        for (int i = 1; i < 10; i++) {    //360
//            sum += n * i;
//        }
//        System.out.println(sum);
//    }
//}





     /*   int sum=0;
        int n=3;
        for(int i=0;i<n;i++){
            sum=sum + (2*n);        //sum fo even

        }
        System.out.println("sum of even numbers is:");     //18
        System.out.println(sum);
    }
    }        */




 /*       int n = 5;                       //5 table
        for (int i =0; i<10; i++){
            System.out.printf("%d X %d = %d\n", n, i, n * i);
        }
    }
}    */



     /*   int n = 5;
        //factorial n=n*n-1*n-2.....
        //5! = 5*4*3*2*1
        int i = 1;
        int factorial = 1;     //`120
        while (i <= n) {
            factorial *= i;
            i++;
        }
        System.out.println(factorial);
    }
}
*/


    /*    int n = 4;
        for (int i=n; i>0; i--){
            for(int j=0; j<i; j++){     //****
                                        //***....
                System.out.print("*");
            }
            System.out.println("\n");
        }
    }

}   */

        //for(i=7; i!=0; i++){
        //    System.out.println();


/* int i=0;
do {
    i++;
    if (i == 2) {
        System.out.println("ending the loop");
        continue;
    }                                                 //java is great   5   java is great  loop ends here
    System.out.println(i);
    System.out.println("java is great");

}while(i<5);
        System.out.println("loop ends here");

        }
*/




    /*
public class helloworld {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("enter any year to check its leap year or not");
        int year = sc.nextInt();                          //2024 IS A LEAP YEAR
        if (((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0))
            System.out.println("is a leap year");
        else
            System.out.println("is not a leap year");
    }

}     */



/*
public class helloworld {
    public static void main(String[] args) {
        //break and countinue
        for (int i = 0; i<50; i++) ;
        System.out.println(i);
        System.out.println("Java is great");
        if(i==2) {
            System.out.println("Ending the loop");
            break;
        }
    }
}
*/


/*
public class helloworld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String website = sc.next();
        if(website.endsWith(".org")){
            System.out.println("this is a organisation website");
        }
        else if(website.endsWith(".com")) {
            System.out.println("this is an commerical website");
        }
        else if(website.endsWith(".in")) {
            System.out.println("this is an indian website");
        }
*/


/*
import java.util.Scanner;

public class helloworld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("tuesday");
            case 3 -> System.out.println("wednesday");
            case 4 -> System.out.println("thursday");
            case 5 -> System.out.println("friday");
            case 6 -> System.out.println("saturday");
            case 7 -> System.out.println("sunday");

        }
    }
}
*/





   /*   Scanner sc = new Scanner(System.in);
        System.out.println("enter your555555555 income in lakhs per annum");
        float tax = 0;
        float income = sc.nextFloat();
        if(tax<2.5){
            tax = tax + 0;
        }
        else if(tax>2.5f && tax < 5f){
            tax = tax + 0.05f * (income - 2.25f);
        }

        else if(tax>5f && tax < 10.0f){
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.2f * (income - 5f);

        }
        else if(income>10.0f){
            tax = tax + 0.05f * (5.0f - 2.5f);
            tax = tax + 0.02f * (10.0f - 5f);
            tax = tax + 0.3f * (income - 10.0f);

        }
        System.out.println("the total tax and the paid by the employee is:"+ tax);
*/

        


        /*
        Byte m1 ,m2 ,m3;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your marks in physics");
        m1 = sc.nextByte();

        System.out.println("enter your marks in chemistry");
        m2 = sc.nextByte();

        System.out.println("enter your marks in math");
        m3 = sc.nextByte();              //sc.hasnext --means check krna
        float avg = (m1+m2+m3)/3.0f;
        System.out.println("your overall percentage is:" + avg);
        if(avg>=40 && m1>=33 && m2>=33 && m3>=33){
            System.out.println("congratulation yor have been promoted");

        }     */


/*
public class helloworld {
    public static void main(String[] args) {
        char var = 'r';
        switch (var) {
            case 'a' -> System.out.println("you are going to become an adult");
            case 'b' -> System.out.println("you are going to join a job!");
            case 'c' -> System.out.println("you are going to grt retired");
            default -> System.out.println("enjoy your life");
        }
        System.out.println("thanks for using my java code!");
    }
}
*/

      /*  int age;
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();

       if (age > 56) {
            System.out.println("you ARE Experinence!");

        } else if (age > 46) {
            System.out.println("you are semi- experienced!");

        } else if (age > 36) {
            System.out.println("you are in semi semi experienced!");

        } else {
            System.out.println(
                    "you are nit experienced!");         */



   /*   Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1; i<11; i++){
            System.out.println(i*n);              // if you enter 6 then 6 table print
       }
      //int sum = 0;
      //  for(int i=0; i<=n; i++) {
     //       sum = sum + i;
     //    }
     //   System.out.println(sum);
        }
    }
*/


/*
public class helloworld {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;
        if (a && b) {
            System.out.println("y");
        } else {         //n
            System.out.println("n");                              //n
        }                                                         //false    //true
        System.out.println(!a);       //it reverse the true and false
        System.out.println(!b);
    }
}
*/



/*
 int age = 18;
 if(age==18){
     if (age==18) {
         System.out.println("yes boy you can drive");
     }                                //yes......
     else{
         System.out.println("no boy you can drive ");
     }
 }*/

        //int age = 6;
        //if(age>18) {
          //  System.out.println("yes boy you can drive!");
       // }
       // else{                                          // no boy you can drive
         //   System.out.println("no boy you cannot drive yet!");
        //}
        

//String myString = "This string contains    double and triple spaces";
//System.out.println(myString.indexOf("   "));        //20 means 3 space in 20 place but when space is not present ans is -1
//System.out.println(myString.indexOf("  "));         //20 --3 space is present then 2 space is also present on 20 position


//String letter = "Dear <|name|>, Thanks a lot!";
//letter = letter.replace("<|name|>", "Khushi");     //Dear Khushi, Thanks a lot  //<| |> use this so only that character is replace
//System.out.println(letter);


//String name = "jack parker";            //jack parker
//name=name.toLowerCase();
//System.out.println(name);


/*
public class helloworld {
    public static void main(String[] args) {
            String name = "Harry";
            System.out.println("I am escape sequence \" double quote");        //I am escape sequence " double quote  --ans   //if you want double court then we use \"  //  \n for new line \t for tab
            System.out.println(name.equals("Harry"));                          //true
            System.out.println(name.equalsIgnoreCase("harRy"));                //return true --means this ingore the not mtlb r is capital or small
            System.out.println(name.equalsIgnoreCase("harRyier"));             //then ans is false because ier is not present
        }
    }
*/


/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
        String modifiedName = "harryrryrry";
        System.out.println(modifiedName.indexOf("rry"));      //2
        System.out.println(modifiedName.indexOf("rry", 4));  //5
        System.out.println(modifiedName.indexOf("rrya", 4));  //-1   //if not match then return -1

        System.out.println(modifiedName.lastIndexOf("rry"));    //5           //this count from last there rry come first
        System.out.println(modifiedName.lastIndexOf("rry", 4));  //2
    }
}
*/



/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
        System.out.println(name.charAt(4));            //y   tell about 4 position value

        System.out.println(name.startsWith("har"));    //false
        System.out.println(name.startsWith("Har"));    //true
        System.out.println(name.endsWith("d"));        //false

        System.out.println(name.indexOf("ry"));      //3--ans  //this tell about that is r come first in 3 position
        System.out.println(name.indexOf("r"));       //2
    }
}
*/



/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
        System.out.println(name.substring(1, 4));               //arr    //end is no count excluded
        System.out.println(name.substring(1, 5));               //arry
        System.out.println(name.replace('r', 'p'));            //Happy
        System.out.println(name.replace("rry","ier"));         //Haier
        System.out.println(name.replace("r","ier"));          //Haieriery
    }
}
*/

/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
        System.out.println(name.substring(2));       //rry   //means index number 2 se start hai or end tak ja rhi hai  //& we count from 0
    }
}
*/


/*
public class helloworld {
    public static void main(String[] args) {

        String nonTrimmedString = "      Harry      ";
        System.out.println(nonTrimmedString);                       //     Harry
        String trimmedString = nonTrimmedString.trim();
        System.out.println(trimmedString);                         //Harry    //this remove all the spaces
        System.out.println(nonTrimmedString.trim());              //second way to remove spaces
    }
}
*/


/*
public class helloworld {
    public static void main(String[] args) {
        String nonTrimmedString = "      Harry      ";             //     Harry
        System.out.println(nonTrimmedString);
    }
}
*/


/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
        String ustring = name.toUpperCase();                        //HARRY
        System.out.println(ustring);
    }
}
*/


/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
        String lstring = name.toLowerCase();  //harry    //change all in lowercase
        System.out.println(lstring);
    }
}
*/


/*
public class helloworld {
    public static void main(String[] args) {
        String name = "Harry";
// int value = name.println(name);
        int value = name.length();
        System.out.println(value);          //5
    }
}
*/


    /*    char grade='B';
        grade = (char)(grade +8);  //char use because char + int give char so we use char that why answer is char
        System.out.println(grade);
        */


/*
public class helloworld{
    public static void main(String[] args) {
//      String name = new String("Khushi");
        String name = "Harry";
        System.out.print("The name is: ");
        System.out.println(name); // The name is: Harry

    }
}
 */


/*
public class helloworld{
    public static void main(String[] args) {
        int a = 6;
        float b = 5.6454f;
        System.out.printf("The value of a is %d and value of b is %f", a, b);   // --both can do the same thing
        System.out.format("The value of a is %d and value of b is %f", a, b);
    }
}
 */



/*
import java.util.Scanner;

public class helloworld {
    public static void main(String[] args) {
    int a = 6;
    float b = 5.6454f;
    System.out.printf("The value of a is %d and value of b is %8.2f", a, b);    //The value of a is 6 and value of b is     5.65--ans   means take 8 space 56 count a one space
    Scanner sc = new Scanner(System.in);
    //    String st1 = sc.next();       //this read only first word
    //    String st = sc.nextLine();   // hello how are you i am fine & enjoy the life successfully   &this read the whole line
    //    System.out.println(st);       //  hello how are you i am fine & enjoy the life successfully
    }
}
*/

/*
public  class helloworld {
    public static void main(String[] args) {
        String myLetter = "Dear Harry, \n\t This is java course is nice.\n\tThanks!";
        System.out.println(myLetter);
    }
}
//Dear Harry,
//This is java course is nice.
//Thanks!
*/





