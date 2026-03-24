package LeetCode;

import java.sql.SQLOutput;
import java.util.Scanner;


/*
//Fibonacci Method 1
public class Placement {
    public static int fibo(int n) {
        if (n <= 1) return n;
        return fibo(n - 1) + fibo(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        System.out.println(fibo(n));
    }
}
//FIBONACCI NO.   --1 1 2 3 5 8 13 21 34 55 89 ...
*/


/*
//Method 2
public class Placement {
    public static int fibo(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1, c = 0;
        for(int i = 0; i<=n;i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.println("Fibonacci(" + n + ") = " + fibo(n));
        sc.close();
    }
}
*/


/*
//Method 3
public class Placement{
    public static int fibo(int n , int[] dp){
        if(n<=1) return n;
        if(dp[n]!=0 ) return dp[n];
        int ans  = fibo(n-1, dp) + fibo(n-2, dp);
        dp[n] = ans;
        return ans;
    }
    public static int fib(int n){
        int[] dp = new int [n+1];
        return fibo(n,dp);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        System.out.println("Fibonacci(" + n + ") = " + fib(n));
        sc.close();
    }
}
*/



//Method 4 tabulation
