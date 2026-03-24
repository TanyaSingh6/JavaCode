package array;

import java.lang.String;
import java.util.ArrayList;
import java.util.Scanner;


/*
//FACTORIAL
public class Recursion {
    public static int fact(int n){
        if(n==1 || n==0) return 1;
        return n * fact(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.println(fact(n));
    }
}
//        Enter n : 5
//        120
*/



/*
//PRINT 1 to n
public class Recursion{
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
//        Enter n :7
//        7
//        6
//        5
//        4
//        3
//        2
//        1
*/


/*
//Print n to 1  --1 Method
public class Recursion{
    public static void print(int x, int n){
        if(x>n) return;           //x
        System.out.println(x);
        print(x+1,n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();
        print(1,n);
    }
}
//        Enter n :5
//        1
//        2
//        3
//        4
//        5
*/



/*
//Print n to 1  --2 Method
public class Recursion{
    static int n;   // 1 way and not take int n simple take print(int x) //print(x+1,n);   2 way by take n
    public static void print(int x){
        if(x>n) return;
        System.out.println(x);
        print(x+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        n = sc.nextInt();
        print(1);
    }
}
//Enter n :5
//1
//2
//3
//4
//5
*/




/*
//Print 1 to n (after recursive call)
public class Recursion{
    public static void print(int n){
        if(n==0) return;     //base call
        print(n-1);     //call  --interchange b/w work and call
        System.out.println(n);   //work
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n :");
        int n = sc.nextInt();
        print(n);
    }
}
//        Enter n :5
//        1
//        2
//        3
//        4
//        5
*/


/*
//Print sum from 1 to n (Parameterised)
public class Recursion {
    public static void sum(int n, int s){
        if(n==0){      //base case
            System.out.println(s);
            return;
        }
        sum(n-1,s+n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sum(n,0);
    }
}
//        Enter n: 7
//        28
*/


/*
//Print sum from 1 to n (Return type)
public class Recursion {
    public static int sum(int n){
        if(n==1 || n==0) return n;
        return n + sum(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.println(sum(n));
    }
}
//        Enter n : 5
//        15
*/


/*
//Make a function which calculates 'a' raised to the power 'b' using recursion   -- a ka power b  a*a*a*a*..a --b times | a* a*a*a*..a --b-1 times
public class Recursion {                 //time complexity is O(b)
    public static int pow(int a, int b){
//        if(a==0 && b==0){   --extra thing
//            System.out.println("Not defined");return 1;
//        }
        if(b==0) return 1;
        return a * pow(a,b-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base : ");
        int a = sc.nextInt();
        System.out.print("Enter power : ");
        int b = sc.nextInt();
        System.out.println(a+" raised to the power "+b+ " is "+pow(a,b));
    }
}
//        Enter base : 2
//        Enter power : 7
//        2 raised to the power 7 is 128
*/


/*
//Power function (logarithmic)
public class Recursion {
//    public static int pow(int a, int b){        // TC = O(b)
//        if(b==0) return 1;
//        return a * pow(a,b-1);
//    }
    public static int pow2(int a, int b){      //TC = O(log b )
        if(b==0) return 1;
        int ans = pow2(a,b/2);
        if(b%2==0) return ans * ans;
        else return ans * ans * 2 ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base : ");
        int a = sc.nextInt();
        System.out.print("Enter power : ");
        int b = sc.nextInt();
        System.out.println(a+" raised to the power "+b+ " is "+pow2(a,b));
    }
}
//        Enter base : 2
//        Enter power : 5
//        2 raised to the power 5 is 32
*/


/*
//FIBONACCI NO.   --1 1 2 3 5 8 13 21 34 55 89 ...
public class Recursion {
    public static int fibo(int n){
        if(n<=1) return n;
        return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        System.out.println(fibo(n));

    }
}
*/


/*
//STAIR PATH
public class Recursion {
    public static int stair(int n){
        if(n<=2) return n;   //--when last one or two stair left then do this
//        if(n==1) return 1;   --diff way of write
//        if(n==2) return 2;
        return stair(n-1) + stair(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        System.out.println(stair(n));
    }
}
//        Enter n :           ---8 ways to walk in stair of 5
//        5
//        8
*/

/*
//MAZE PATH
public class Recursion {
    public static int maze(int row,int col,int m, int n){
        if(row==m||col==n) return 1;
      //  if(row==m && col==n) return 1;
     //   if(row>m || col>n) return 0;
        int rightWays = maze(row,col+1,m,n);
        int downWays = maze(row+1,col+1,m,n);
        return rightWays + downWays;
    }
    public static int maze2(int m, int n){         //niche se up tak bhi kr skte hai //2nd Method
        if(m==1 || n==1) return 1;
        int rightWays = maze2(m,n-1);
        int downWays = maze2(m-1,n);
        return rightWays + downWays;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.print("Enter m : ");
        int m = sc.nextInt();
 //       System.out.println(maze(1,1,m,n));
        System.out.println(maze2(m,n));
    }
}
//        Enter n : 5
//        Enter m : 4
//        15


//        Enter n : 4    by maze 2
//        Enter m : 3
//        10
*/

/*
//Pre in post
public class Recursion{
    public static void pip(int n){
        if(n==0) return;
        System.out.println("pre "+n);    //pre
        pip(n-1);
        System.out.println("in "+n);     //in
        pip(n-1);
        System.out.println("post "+n);    //post
    }
    public static void main(String[] args) {
        pip(3);
    }
}
//321112111232111211123
//pre 3 --ans
//pre 2
//pre 1
//in 1
//post 1
//in 2
//pre 1
//in 1
//post 1
//post 2
//in 3
//pre 2
//pre 1
//in 1
//post 1
//in 2
//pre 1
//in 1
//post 1
//post 2
//post 3
*/


/*
public class Recursion {
    public static void main(String[] args) {
        int[] arr = {4,7,1,3,8,6,9,3,6};
        for(int ele : arr){                            //4 7 1 3 8 6 9 3 6 --ans-iterative code
            System.out.print(ele+" ");
        }
        //        for(int i=0;i<arr.length;i++){     //4 7 1 3 8 6 9 3 6
//            System.out.print(arr[i]+" ");
        System.out.println();
    }
}
*/


/*
public class Recursion {
    public static void print(int i, int n) {
        if (i > n) return;
        System.out.print(i + " ");
        print(i + 1, n);     //1 2 3 4 5 6 7
    }

    public static void main(String[] args) {
        int[] arr = {4, 7, 1, 3, 8, 6, 9, 3, 6};
        print(1, 7);         //1 2 3 4 5 6 7           //recursive code
    }
}*/


/*
//Transversing array using recursion
public class Recursion {
    public static void print(int i, int[] arr) {
        if (i==arr.length) return;
        System.out.print(arr[i] + " ");
        print(i + 1, arr);   //  4 7 1 3 8 6 9 3 6
    }
    public static void main(String[] args) {
        int[] arr = {4, 7, 1, 3, 8, 6, 9, 3, 6};
        print(0, arr);
    }
}
*/


/*
//Skip a character  //print string
public class Recursion {
    public static void print(int i,String s){
        if(i==s.length()) return;
        System.out.print(s.charAt(i));   //print
        print(i+1,s);
    }
    public static void main(String[] args){
        String s = "Tanya";
        print(0,s);
    }
}
*/


/*
//Remove all occurance of 'a' from a string.
public class Recursion {
    public static void skip(int i,String s, String ans) {
        if (i == s.length()) {
            System.out.println(ans);
            return;
        }
        if (s.charAt(i) != 'a') ans += s.charAt(i);
        skip(i + 1, s, ans);
//        if (s.charAt(i) != 'a') skip(i + 1, s, ans + s.charAt(i));
//        else skip(i + 1, s, ans);
    }
    public static void main(String[] args) {
        String s ="Tanya mahadev";
        skip(0,s,"");
    }
}
// Tny mhdev
*/

/*
//Print subsets of a string with unique characters.
public class Recursion {
    public static void printSubsets(int i, String s,String ans){
        if(i==s.length()){
            System.out.println(ans);
            return;
        }
        char ch = s.charAt(i);
        printSubsets(i+1,s,ans+ch);   //take
        printSubsets(i+1,s,ans);        //not take
    }
    public static void main(String[] args) {
        String s = "abcd";
        printSubsets(0,s,"");
    }
}
//        abcd
//        abc
//        abd
//        ab
//        acd
//        ac
//        ad
//        a
//        bcd
//        bc
//        bd
//        b
//        cd
//        c
//        d
*/

/*
public class Recursion {
    static ArrayList<String> arr = new ArrayList<>();
    public static void printSubsets(int i, String s,String ans){
        if(i==s.length()){
            arr.add(ans);
            return;
        }
        char ch = s.charAt(i);
        printSubsets(i+1,s,ans);        //not take
        printSubsets(i+1,s,ans+ch);   //take
    }
    public static void main(String[] args) {
        String s = "tan";
        arr = new ArrayList<>();    //reset
        printSubsets(0,s,"");
        System.out.println(arr);
    }
}
//[, n, a, an, t, tn, ta, tan]
*/

/*
public class Recursion {
    public static void printPermutation(String ans, String s){
        if(s.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            String left = s.substring(0,i);    //0 se i-1 tak
            String right = s.substring(i+1);   //i+1 se
            printPermutation(ans+ch,left+right);
        }
    }
    public static void main(String[] args) {
        String s = "abc";
        printPermutation("",s);
    }
}          //time complexcity O(2 power n)
//        abc
//        acb
//        bac
//        bca
//        cab
//        cba
*/



/*
//Greaters Common Divisor of 2 numbers.
public class Recursion {
    public static int hcf(int a, int b){          //TC = O(min(a,b))
        for(int i=Math.min(a,b);i>=1;i--){
            if(a%i==0 && b%i==0) return i;
        }
        return 1;
    }
    public static int gcd(int a, int b){             //optimised
        if(b%a==0) return a;
        return gcd(b%a,a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a : ");
        int a = sc.nextInt();
        System.out.print("Enter b : ");
        int b = sc.nextInt();
//        System.out.println(hcf(a,b));
        System.out.println(gcd(a,b));
    }
}
// Enter a : 24
// Enter b : 60
//        12
*/




/*
//Generate all binary strings of length n without consecutive 1's    1 ke baad 1 nhi hona chahiye
 public class Recursion {
     public static void printStrings(String s, int n){
         int m = s.length();
         if(m==n){
             System.out.println(s);
             return;
         }
         if(m==0 || s.charAt(m-1)=='0'){
             printStrings(s+1,n);
             printStrings(s+0,n);
         }
         else printStrings(s+0,n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printStrings("",n);
   }
}
 */


/*
//Generate Parentheses
public class Recursion {
    public static void print(int open, int close, int n, String s){
        if(s.length()==2*n){
            System.out.println(s);
            return;
        }
        if(open<n) print(open+1,close,n,s+"(");
        if(close<open) print(open,close+1,n,s+")");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        print(0,0,n,"");
    }
}
//        3
//        ((()))
//        (()())
//        (())()
//        ()(())
//        ()()()
*/



/*
//Count and Say         //3322251----23321511------2 bar 3 2 bar 2 1 bar 5 1 bar 1
class Solution {
    public String countAndSay(int n) {    //unable to find string because only int n
        if(n==1) return "1";      //base case
        String s = countAndSay(n-1) + "@";
        //now we have to modify s
        String ans = "";
        int i = 0; j=0;
        while(j<s.length()){
            if(s.charAt(i)==s.charAt(j))) j++;
            else{
                int len = j-i;
                ans += len;
                ans += s.charAt(i);
                i = j;     j bhi i pr aa jayega
            }
        }
        // int len = j-1;
        // ans += len;
        // ans += s.charAt(i);
        return ans;
    }
}
*/



//MAZE PATH
public class Recursion {
    public static int maze(int row,int col,int m, int n){
        if(row==m||col==n) return 1;
        //  if(row==m && col==n) return 1;
        //   if(row>m || col>n) return 0;
        int rightWays = maze(row,col+1,m,n);
        int downWays = maze(row+1,col+1,m,n);
        return rightWays + downWays;
    }
    public static int maze2(int m, int n){         //niche se up tak bhi kr skte hai //2nd Method
        if(m==1 || n==1) return 1;
        int rightWays = maze2(m,n-1);
        int downWays = maze2(m-1,n);
        return rightWays + downWays;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.print("Enter m : ");
        int m = sc.nextInt();
        //       System.out.println(maze(1,1,m,n));
        System.out.println(maze2(m,n));
    }
}









class Solution{
    public int[] countBits(int n){
        int[]ans=new int[n+1];
        for(int i=0;i<n;i++){
            String str=Integer.toBinaryString(i);
            ans[i]=count_One(str);

        }
        return ans;
    }
    public int count_One(String binary){
        int count=0;
        for(int i=0;i<binary.length();i++){
            if(binary.charAt(i)==1){
                count++;
            }
        }
        return count++;
    }
}






















