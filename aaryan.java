







/*
import java.util.Scanner;
public class aaryan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();                          //7
        System.out.println(a > 8);                       //false
        System.out.println(7 * 49 / 7 + 35 / 7);              //54
    }
}
*/




/*
import java.sql.SQLOutput;
import java.util.Scanner;
public class aaryan {
    public static void main(String[] args) {
//        byte x = 5;
//        int y = 6;
//        short z = 8;
//        int a = y+z;
//        float b = 6.54f + x;
//        System.out.println(b);          //11.54

        //Increment and Decrement Operators
        int i = 56;
//        int b = i++;             //first b is assigned i then
        System.out.println(i++);     //56
        System.out.println(i);       //57
        int j = 67;
//        int c = ++j;
        System.out.println(++j);     //first j is incremented then j is assigned     //68
        System.out.println(j);                                                      //68

        int y = 7;
        System.out.println(++y *8);           //64
        char ch = 'a';
        System.out.println(++ch);             //b
    }
}
*/





/*
import java.util.Scanner;
public class aaryan {
    public static void main(String[] args) {
        int a =  4;
        int b = 9;
        b *= 3;                                //assignment operator
        System.out.println(b);                 //27
        System.out.println(64>5 && 64>98);     //false --logical operator
        System.out.println(64>5||64>98);
        //bitwise operator   ---//10 //11  //10--ans
        int x = 6*5-34/2;
        int y = 6/5-34*2;
        System.out.println(x);           //13           ---precedence & Associativity ---left to right which first come  //++,=  --right to left
        int A = 1;
        int B = 4;
        int C = 5;
        int k = b*b - (4*a*c)/(2*a);   //(b*b- 4*a*c)/(2*a)
        System.out.println(k);        //-120-ans
    }
}
*/




/*
//Write a program to detect whether a number entered by the user is interger or not.
import java.util.Scanner;
public class aaryan {
    public static void main(String[] args) {
        System.out.println("Enter your number");              //Enter your number
        Scanner sc = new Scanner(System.in);                  //4
        System.out.println(sc.hasNextInt());                  //true
    }
}
*/

/*
//Write a program which aks the user to enter his/her name and greets them with "Hello" <name> have a good day" text.
import java.util.Scanner;
public class Aaryan {
    public static void main(String[] args) {
        System.out.println("What is your name");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("Hello" + name + "have a good day!");
    }
}
*/



/*
import java.util.Scanner;

public class aaryan {
    public static void main(String[] args) {
        System.out.println("Taking Input From the User");
        Scanner sc = new Scanner(System.in);
//            System.out.println("Enter number 1");
////        int a = sc.nextInt();
//            float a = sc.nextFloat();
//            System.out.println("Enter number 2");
////        int a sc = nextInt();
//            float a = sc.nextFloat();
////        int sum = a + b;
//            float sum = a + b;
//            System.out.println("The sum of these numbers is");
//            System.out.println(sum);
//or        boolean b1 = sc.hasNextInt();                           //Taking Input From the User --ans
//        System.out.println(b1);                                 //7          //true
        String str = sc.next();
        System.out.println(str);                                  //Taking Input From the User       //hello      //hello

    }
}
*/


import java.util.Scanner;
/*
public class aaryan {
    public static void main(String[] args){
        byte age = 34;
        int age2 = 56;
        short age3 = 87;
        long ageDino = 5666666666L;
        char ch = 'A';
        float f1 = 5.6f;
        double d1 = 4.66;
        boolean a = true;
        System.out.println(age);
        String str = "Harry";
        System.out.println(str);
    }
}

*/
/*
//Print n to 1
public class {
    public static void print(int n) {
        if(n==0) return;
        System.out.println(n);
        print(n-1);
    }

    public static void main(ARRAY.String[] args) {
        Scanner sc = new Scanner (System .in);
        System.out.print("Enter n :");
        int n = sc.nextInt();
        print(n);
    }
}
*/

public class aaryan{
    public static void print(int n){
        if(n==0) return;
        System.out.println(n);
        print(n-1);
    }
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter n :");
            int n = sc.nextInt();
            print(n);
    }
}

