package array;

import java.util.Arrays;
import java.util.Scanner;



/*
//ARRAY
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[7];
        for (int i = 0; i <= 6; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i <= 6; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
//        1  --input
//        2
//        3
//        4
//        5
//        6
//        7
//        1 2 3 4 5 6 7
*/


/*
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i <= n-1; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i <= n-1; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
//Enter Array Size:5
//        6 7 6 7 7   --input
//        6 7 6 7 7
*/


/*
public class parwati {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        System.out.println(arr[2]);
    }                //30
}
*/


/*
public class parwati {
    public static void main(String[] args) {
//        int arr[];     //diff way of declaration
//        arr = new int[5];
        int[] arr = new int[5];
        //initialising individual element
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;
        //output of array elements
        System.out.print(arr[0] + " ");   //10 20
        System.out.print(arr[1]);
        //update
        arr[0] = 99;
        System.out.println(arr[0]);  //99

        //output -> loop
        for(int i=0; i<=6; i++){
            System.out.println(arr[i]+" ");
        }
    }
}
*/



/*
public class Array {
    public static void main(String[] args) {
    int[] arr = {10, 20, 30, 40}
        {50, 60, 68, 5, 7 };
        int n = arr.length;
//      System.out.println(arr.length)    //9   --length of this array
        System.out.println(n);
        for(int i =0;i<n;i++){    //or i<arr.length
            System.out.print(arr[i]+" ");
        }
    }                //9
}                   //10 20 30 40 50 60 68 5 7
*/


/*  //print index
public class Array {
    public static void main(String[] args) {
        //input  -> loop
        Scanner sc = new Scanner(System.in);
        int[] arr = {81, 45, 67, 100, 34, 56, 24};
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] < 35)
                System.out.print(i + " ");
        }
    }       //4 6
}
*/


/*
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {81, 45, 67, 100, 34, 56, 24, 19, 4, 5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum);

    }       //435
}
*/


/*  //LINEAR SEARCH
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER TARGET Element:");
        int x = sc.nextInt();
        System.out.print("Enter Array Size:");
        int n = sc.nextInt();
        int[] arr = new int[n];      //make array
        System.out.print("Enter Array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean flag = false;     //false means not found
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                flag = true;   //true means found
                break;
            }
        }
        if(flag==true) System.out.println("Element Found");
        else System.out.println("Element not found");
    }
}
//ENTER TARGET Element:5
//Enter Array Size:5
//Enter Array elements:6 5 7 5 7
//Element Found
*/


/*
//FIND Maximum value
public class Array {
    public static void main(String[] args) {
        int[] arr = {10, -8, 430, 12, 5, 56, 3, 78};
        int n = arr.length;
        int mx = arr[0];     //mx=-1 but it not work for the -ve no.
        for(int i=1;i<n;i++){         //430
            if(arr[i]>mx) mx = arr[i];
        }
        System.out.println(mx);
    }
}
*/


/*
public class Array {
    public static void main(String[] args) {
        int[] arr = {10, 8, 430, 12, 5, 56, 3, 78};
        int n = arr.length;
        int mx = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
            if (arr[i] > mx) mx = arr[i];
            //mx=Math.Max(mx = arr[i]);
        }
        System.out.println(mx);
    }                                 //430
}
*/


/*
//Second Largest Max Array
public class parwati {
    public static void main(String[] args) {
        int[] arr = {-10, 8, 430, 12, 5, 56, 3, 78};
        int n = arr.length;
        int mx = Integer.MIN_VALUE;
        for (int i = 1; i < n; i++) {
         //   if (arr[i] > mx) mx = arr[i];
            mx=Math.max(mx, arr[i]);
        }

        int smx = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
          //if(arr[i]>smx && arr[i]!=mx) smx = arr[i];  //--in one line
            if(arr[i]!= mx)
                smx = Math.max(smx,arr[i]);
        }
        System.out.println(mx);
        System.out.println(smx);

    }                                 //430
}                                     //78
*/


/* PASS BY REFERENCE
public class parwati {
    public static void main(String[] args) {
        int[] arr = {10, 8, 430, 12, 50};
        System.out.println(arr[0]);    //10
        change(arr);
        System.out.println(arr[0]);    //90
    }
//    public static void change(int[] x ){       //reference type or parameter type and parameter name
//    x[0] = 90;   //same 90 ans if we take x in place of arr //90

    public static void change(int[] arr){
        arr[0] = 90;
    }
}
*/


/*
//Array Sort
import java.util.Arrays;
public class parwati {
    public static void main(String[] args) {
        int[] arr = {30, 10, 40, 23, 89, 34};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        Arrays.sort(arr);
        System.out.println();
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
}
*/


/*
//for each loop
import java.util.Arrays;
public class parwati {
    public static void main(String[] args) {
        int[] arr = {30, 10, 40, 23, 89, 34};
        for(int ele : arr){              //for print  in place of ele you can also take x--like for(int x :arr)
            System.out.print(ele+" ");
        }
        Arrays.sort(arr);
        System.out.println();
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
//        30 10 40 23 89 34
//        10 23 30 34 40 89
 */


/*   //SHALLOW COPY AND DEEP COPY
import java.util.Arrays;
public class parwati {
    public static void main(String[] args) {
        int[] arr = {30, 10, 40, 23, 89, 34};
        for (int ele : arr) {   //for print
            System.out.print(ele + " ");
        }
        System.out.println();
        int[] nums = arr;   //shallow copy of array
        nums[0] = 70;       //70---array change in copy it is a same array
        System.out.println(arr[0]);

//        //deep copy  --changes not change in real array
//        int[] brr = Arrays.copyOf(arr,arr.length);
//        brr[0] = 70;
//        System.out.println(arr[0]);   //30

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");

//         int[] crr = new int [arr.length];   //second way to print array copy
//         for(int i=0;i<arr.length;i++){
//              crr[i] = arr[i];
//         }
//         crr[0] = 100;
//         System.out.println(arr[0]);  //30
        }
    }
}

//        30 10 40 23 89 34
//        30 10 40 23 89 34
*/





/*
//ArrayList
import java.util.ArrayList;
public class Array {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(6);  //6 is capacity not element
        arr.add(0,10);      //if element not in arraylist and try to print then give error but in array give default 0
        arr.add(1,20);
        arr.add(2,30);
        arr.add(3,40);
        arr.add(4,50);
        arr.add(5,60);
        System.out.println(arr.size());      //6
//        System.out.println(arr);      //      [10, 20, 30, 40, 50, 60]   --print all element
//        System.out.print(arr.get(0));   //10  --print one-one element
        for(int i=0;i<=5;i++){
            System.out.print(arr.get(i)+" ");   //10 20 30 40 50 60  print all element one by one
        }
        System.out.println();
        arr.set(2,300);   //modify          --  10 20 300 40 50 60
        for(int i=0;i<=5;i++){
            System.out.print(arr.get(i)+" ");
        }
        arr.add(90);                     //10 20 300 40 50 60 90
        System.out.println();
        System.out.println(arr.size());     //now size is --7
        for(int i=0;i<=arr.size();i++){     //in Arraylist in place of size-5 we can also write arr.size()
            System.out.print(arr.get(i)+" ");
        }
    }
}
//        6
//        10 20 30 40 50 60
//        10 20 300 40 50 60
//        7
//        10 20 300 40 50 60 90
*/


/*
import java.util.ArrayList;
public class Array {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list + " " + list.size());    //-- [] 0
        list.add(60);           //we can'nt write list.add(0,10)  because arraylist is empty
        System.out.println(list+" "+list.size());
        list.add(20);
        System.out.println(list+" "+list.size());
        list.remove(1);
        System.out.println(list+" "+list.size());
        list.add(70);                                      //in place of remove element 70 come
        System.out.println(list+" "+list.size());
    }
}
//        [] 0
//        [60] 1
//        [60, 20] 2
//        [60] 1
//        [60, 70] 2
*/



/*
//Array those sum is equal to the given value x.
public class Array {
    public static void main(String[] args) {
        int[] arr = {3, 0, 8, 5, 4, 9, 2};
        int x = 9;
        int n =arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==x){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}
//    0 9
//    5 4
*/


/*
//Reverse the array without using any extra array
//Method 1
public class Array {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};     //i+j = n-1  //j= n-1-i
        int n = arr.length;
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        //reverse
        for(int i=0;i<n/2;i++){
            int temp = arr[i];
            arr[i] = arr[n-1-i];
            arr[n-1-i] = temp;
        }

//        for(int i=0;i<n/2;i++){
//           int j = n-1-i;
//           int temp = arr[i];
//           arr[i] = arr[j];
//           arr[j] = temp;
//        }

        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
//  10 20 30 40 50 60 70
//  70 60 50 40 30 20 10
*/


/*
//Method 2   -- Reverse
//Two Pointer
public class Array {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};     //i+j = n-1  //j= n-1-j
        int n = arr.length;
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        //reverse
        int i=0, j= n-1;
      //  int i= 1, j=5;         //10 60 50 40 30 20 70 --1 to 5 part of array reverse
        while(i<=j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
//  10 20 30 40 50 60 70
//  70 60 50 40 30 20 10
*/


/*  //k=5;n=7 nik pr you get the index    //k=9   n=4  k=k%n     //k=3 n=7  n-k
//ROTATE ARRAY 'a' by k steps, where k is non-negative without using extra array k=k%n-if k is maximum, when small k small then k=k-n;
class Solution {
    public void reverse(int[] nums, int i, int j){
        while(i<=j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n= nums.length;
        k= k%n;
        reverse(nums,0,n-k-1);
        reverse(nums,n-k,n-1);
        reverse(nums,0,n-1);
    }
}
*/


/*
//Sort the array of 0's and 1's;    method 1--Array.sort(arr);
//Method 2;    //2 Pass Solution because two time loop use
public class Array {
    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 1, 1, 0, 0, 0, 1, 0};
        int n = arr.length;
        int noOfZeroes = 0, noOfOnes = 0;
        for(int i=0;i<n;i++){                  //calculate
            if(arr[i]==0) noOfZeroes++;
            else noOfOnes++;
        }
        for(int i=0;i<n;i++){                   //in one way
            if(i<noOfZeroes) arr[i] = 0;
            else arr[i] = 1;

        }

//        for(int i=0;i<noOfZeroes;i++){
//            arr[i] = 0;
//        }
//        for(int i=noOfZeroes;i<n;i++){
//            arr[i] = 1;
//        }
        for(int ele : arr){                     //0 0 0 0 0 0 1 1 1 1
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
*/


/*
//  1 Pass Solution
public class Array {
    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 1, 1, 0, 0, 0, 1, 0};
        int n = arr.length;
        int i = 0, j = n - 1;
        while (i < j) {                         //this method 2 code give error in some ques give wrong answer  0,0,0,1,1,1,  or 1,0,0,1,1,0
            if (arr[i] == 0) i++;
            if (arr[j] == 1) j--;  //or we use--else if--in place of if(i>j)
            if(i>j) break;                     //this help to make this code correct
            if (arr[i] == 1 && arr[j] == 0) {   //--else if--  or if(i<j && arr[j]==0)   //same as swap
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        for (int ele : arr) {                     //0 0 0 0 0 0 1 1 1 1
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
*/


/*
//Sort the array of 0's , 1's, 2's.
public class Array {
    public static void main(String[] args) {
        int[] arr = {0,1,2,0,1,2,1,2,0,0};
        int n = arr.length;
        //Method 1
        int noOfZeroes = 0, noOfOnes = 0;
        for(int i=0; i<n;i++){
            if(arr[i]==0 ) noOfZeroes++;
            if(arr[i]==1) noOfOnes++;
        }
        for(int i=0; i<n;i++){
            if(i<noOfZeroes) arr[i] = 0;
            else if(i<noOfZeroes+noOfOnes) arr[i]=1;        //0 0 0 0 1 1 1 2 2 2 --by two pass solution
            else arr[i] = 2;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
*/


/*
// Method 2-- 3 Pointer approach--lo,mid,hi--Dutch Flag Algorithm  --low ke baad sare 0 hone chahiye or low ke baad 1
//Dutch Flag Algorithm
public class Array {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 0, 1, 2, 1, 2, 0, 0};         //0 0 0 0 1 1 1 2 2 2
        int n = arr.length;
        int mid = 0, hi = n - 1, lo = 0;
        while(mid<=hi){
            if(arr[mid]==0){
                int temp = arr[mid];
                arr[mid] = arr[lo];
                arr[lo] = temp;
                lo++; mid++;
            }
            else if(arr[mid]==1) mid++;
            else{   //arr[mid] == 2
                int temp = arr[mid];
                arr[mid] = arr[hi];
                arr[hi] = temp;
                hi--;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
*/


/*  //merging
//methods second of Two Sorted Array
public class Array {
    public static void main(String[] args) {
        int[] a = {2 ,3,5,4};
        int[] b = {6,2,54,9};
        Arrays.sort(a);
        Arrays.sort(b);
        int[] c = new int[a.length+b.length];
        int i=a.length-1, j=b.length-1;
        int k = c.length-1;
        //merging
        while(i>=0 && j>=0){
            if(a[i]>=b[j]){
                c[k]=a[i];
                k--; i--;
            }
            else{
                c[k]=b[j];
                k--; j--;
            }

        }
        if(j==0){
            while(i>=0){
                c[k]=a[i];
                k--;
                i--;
            }
        }
        if(i==0){
            while(j>=0){
                c[k]=b[j];
                k--;
                j--;
            }
        }
        for(int ele: c){
            System.out.print(ele+" ");
        }
    }
}
//0 2 3 4 5 6 9 54   --//but there is error we not want 0
*/



/*
//Merge two sorted arrays in one signal array
public class Array {
    public static void main(String[] args) {
        int[] a = {11,33,42,71};
        int[] b = {26,54,69,81};
        int[] c = new int[a.length + b.length];
        int i = 0, j=0, k=0;
        //merging
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]){
                c[k] = a[i];
                i++; k++;
            }
            else{
                c[k] = b[j];
                j++; k++;
            }
            //   k++;     //also write here k++
        }
        if(i==a.length){     //now take elements from b only if a element over
            while(j<b.length){      //11 26 33 42 54 69 71 81
                c[k] = b[j];
                j++; k++;
            }
        }
        if(i==b.length){    //now take elements from a only
            while(j<a.length){
                c[k] = a[j];
                i++; k++;
            }
        }
        for(int ele : c){
            System.out.print(ele+" ");
        }

    }
}
*/

/*
//Next greatest element
//Method 1 : Brutz Force   //in previous next gretest in ans[0] = -1
public class Array {
    public static void main(String[] args) {
        int[] arr = {12, 8, 41, 37, 2, 49,16,28,21};
        int n = arr.length;
        int[] ans = new int[n];
        ans[n-1] = -1;
        for(int i = 0;i<n-1;i++){
            int mx = Integer.MIN_VALUE;
            for(int j=i+1;j<n;j++){
                mx = Math.max(mx,arr[j]);
            }
            ans[i] = mx;
        }
        for(int ele : arr){
            System.out.print(ele+" ");

        }
        System.out.println();
        for(int ele : ans){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
// 12 8 41 37 2 49 16 28 21
// 49 49 49 49 49 28 28 21 -1
*/



/*
//Method 2
public class Array {
    public static void main(String[] args) {       //  21 ke baad 28 ke bbad 28
        int[] arr = {12, 8, 41, 37, 2, 49,16,28,21};
        int n = arr.length;
        int[] ans = new int[n];
        ans[n-1] = -1;
        int nge = arr[n-1];
        for(int i=n-2;i>=0;i--){      //one ques is to find previous node
            ans[i] = nge;
            nge = Math.max(nge,arr[i]);
        }
        for(int ele : arr){
            System.out.print(ele+" ");

        }
        System.out.println();
        for(int ele : ans){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
//  12 8 41 37 2 49 16 28 21
//  49 49 49 49 49 28 28 21 -1
*/


/*
//  Reverse array without temp
public class Array {

    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            // Swap arr[start] and arr[end] without a temp variable
            arr[start] = arr[start] + arr[end];
            arr[end] = arr[start] - arr[end];
            arr[start] = arr[start] - arr[end];
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] myArray = {1, 2, 3, 4, 5};
        reverseArray(myArray);

        System.out.print("Reversed Array: ");
        for (int num : myArray) {
            System.out.print(num + " ");
        }
        System.out.println(); //newline
    }
}
*/

public class Array{
    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println(maxProfit(prices));
    }

    public static int maxProfit(int prices[]) {
        int n = prices.length;
        int max_Profit = 0;
        int buy_price = prices[0];

        for (int i = 1; i < n; i++) {
            int curr_profit = prices[i] - buy_price;

            if (curr_profit > max_Profit) {
                max_Profit = curr_profit;
            }

            if (prices[i] < buy_price) {
                buy_price = prices[i];
            }
        }

        return max_Profit;  // ✅ return after the loop finishes
    }
}

