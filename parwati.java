/* public class parwati {
    public static void main(String[] args) {
        for(int i=1;i<=5; i++){
            System.out.println("*****");
        }
    }
}
//        *****
//        *****
//        *****
//        *****
//        *****


 */

import ARRAY.String;

import java.util.Scanner;

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows and columns:");
        int m = sc.nextInt();
        int n = sc.nextInt();

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
//Enter the rows and columns:5 4
//* * * *
//* * * *
//* * * *
//* * * *
//* * * *
 */

/*
//NumberSquare
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
//        Enter n:5
//        1 2 3 4 5
//        1 2 3 4 5
//        1 2 3 4 5
//        1 2 3 4 5
//        1 2 3 4 5
*/



/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:3
//        1 1 1
//        2 2 2
//        3 3 3

 */

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((char)(j+64)+ " ");    //(j+97) for small alphabet
            }
            System.out.println();
        }
    }
}
//Enter n: 5
//A B C D E
//A B C D E
//A B C D E
//A B C D E
//A B C D E
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:4
//        *
//        * *
//        * * *
//        * * * *
*/



/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:4
//        1
//        2 2
//        3 3 3
//        4 4 4 4

*/
/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n+1-i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
//        Enter n:5
//        * * * * *
//        * * * *
//        * * *
//        * *
//        *
*/

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(2*j-1 + " ");
            }
            System.out.println();
        }
    }
}
//        Enter n:5
//        1
//        1 3
//        1 3 5
//        1 3 5 7
//        1 3 5 7 9
*/


/*   //2nd way
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=2*i; j+=2) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
//        Enter n:5
//        1
//        1 3
//        1 3 5
//        1 3 5 7
//        1 3 5 7 9
*/



/*   //3rd ways
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            int a=1;                        //har line me start karenge
            for (int j = 1; j <= i; j++) {
                System.out.print(a + " ");
                a+=2;
            }
            System.out.println();
        }
    }
}
//Enter n:5
//        1
//        1 3
//        1 3 5
//        1 3 5 7
//        1 3 5 7 9
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(a + " ");   //or here you can also write (a++ + " ")
                a++;
            }
            System.out.println();
        }
    }
}
//Enter n:5
//        1
//        2 3
//        4 5 6
//        7 8 9 10
//        11 12 13 14 15
 */



/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        int mid = n/2 +1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == mid || j == mid)
                    System.out.print("*" + " ");
                else
                    System.out.print(" " + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:5
//            *
//            *
//        * * * * *
//            *
//            *
*/

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        int mid = n/2 +1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j || i+j == n+1)
                    System.out.print("*" + " ");
                else
                    System.out.print(" " + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:5
//        *         *
//          *    *
//            *
//         *     *
//       *         *
*/

/*
//binary triangle
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) System.out.print(1 + " ");
                else System.out.print(0 + " ");
            }
            System.out.println();
        }
    }
}
//        Enter n:5
//        1
//        0 1
//        1 0 1
//        0 1 0 1
//        1 0 1 0 1
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if(i+j>n) System.out.print("*" + " ");
                else System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}
//Enter n:5
//                *
//              * *
//            * * *
//          * * * *
//        * * * * *
*/


/*
//composite triangle
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" " + " ");
            }
            for (int j=1;j<=i;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
//        Enter n:5
//                1
//              1 2
//            1 2 3
//          1 2 3 4
//        1 2 3 4 5
*/


/*public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" " + " ");
            }
            for (int j=1;j<=i;j++){
                System.out.print("*" +  " ");
            }
            System.out.println();
        }
    }
}
//Enter n:5
//                *
//              * *
//            * * *
//          * * * *
//        * * * * *
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" " + " ");
            }
            for (int j=1;j<=i;j++){
                System.out.print((char)(j+64) +  " ");
            }
            System.out.println();
        }
    }
}
//Enter n:5
//        A
//      A B
//    A B C
//  A B C D
//A B C D E
*/

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= n-i; j++) {  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=n;j++){  //stars
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:5
//                * * * * *
//              * * * * *
//            * * * * *
//          * * * * *
//        * * * * *
*/

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= n-i; j++) {  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=2*i-1;j++){  //stars
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
//Enter n:4
//              *
//            * * *
//          * * * * *
//        * * * * * * *
*/


/*
//2nd Method
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();

        int nsp = n-1;
        int nst = 1;
        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= nsp; j++) {  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=nst;j++){  //stars
                System.out.print("*" + " ");
            }
            System.out.println();
            nsp--;
            nst += 2;
        }
    }
}
//Enter n:4
//              *
//            * * *
//          * * * * *
//        * * * * * * *
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= n-i; j++) {  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=i;j++){  //stars
                System.out.print(j + " ");
            }
            for(int j=i-1;j>=1;j--){  //stars
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}
//Enter n:5
//               1
//             1 2 1
//           1 2 3 2 1
//          1 2 3 4 3 2 1
//        1 2 3 4 5 4 3 2 1
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();

        for(int i=1;i<=2*n-1;i++){
            System.out.print("*"+" ");
        }
        System.out.println();
        n--;

        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= n+1-i; j++) {  //stars
                System.out.print("*" + " ");
            }
            for(int j=1;j<=2*i-1;j++){  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=n+1-i;j++){  //stars
                System.out.print("*" + " ");
            }

            System.out.println();
        }
    }
}
//Enter n:5
//        * * * * * * * * *
//        * * * *   * * * *
//        * * *       * * *
//        * *           * *
//        *               *
*/


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();

        for(int i=1;i<=2*n-1;i++){
            System.out.print("*"+" ");
        }
        System.out.println();
        n--;
        int nsp = 1;
        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= n+1-i; j++) {  //stars
                System.out.print("*" + " ");
            }
            for(int j=1;j<=nsp;j++){  //spaces
                System.out.print(" " + " ");
            }
            nsp+= 2;
            for(int j=1;j<=n+1-i;j++){  //stars
                System.out.print("*" + " ");
            }

            System.out.println();
        }
    }
}
//Enter n:5
//        * * * * * * * * *
//        * * * *   * * * *
//        * * *       * * *
//        * *           * *
//        *               *
*/

/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();

        for(int i=1;i<=2*n-1;i++){
            System.out.print(i+" ");
        }
        System.out.println();
        n--;
        int nsp=1;

        for (int i = 1; i <= n; i++) {  //rows
            int a = 1;
            for (int j = 1; j <= n+1-i; j++) {  //stars
                System.out.print(a++ + " ");
            }
            for(int j=1;j<=nsp;j++){  //spaces
                System.out.print(" " + " ");
                a++;
            }
            nsp +=2;
            for(int j=5;j<=n+5-i;j++){  //stars
                System.out.print(a++ + " ");
            }

            System.out.println();
        }
    }
}
//Enter n:5
//        1 2 3 4 5 6 7 8 9
//        1 2 3 4   6 7 8 9
//        1 2 3       7 8 9
//        1 2           8 9
//        1               9
 */


/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        int nsp = n-1;
        int nst = 1;
        for (int i = 1; i <= n; i++) {  //rows
            for (int j = 1; j <= nsp; j++) {  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=nst;j++){  //stars
                System.out.print("*" + " ");
            }
            nsp--;
            nst += 2;
            System.out.println();
        }
        nsp = 1;
        nst = nst - 4;
        for (int i = 1; i <= n-1; i++) {  //rows
            for (int j = 1; j <= nsp; j++) {  //spaces
                System.out.print(" " + " ");
            }
            for(int j=1;j<=nst;j++){  //stars
                System.out.print("*" + " ");
            }
            nsp++;
            nst -= 2;
            System.out.println();
        }
    }
}
//Enter n:4
//              *
//            * * *
//          * * * * *
//        * * * * * * *
//          * * * * *
//            * * *
//              *
*/


/*
//Number Spiral     min(i,j) print min
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    //  ||5 6 7 as b 3 2 1 in row   || 5 6 7 as a 3 2 1 in columns
        System.out.print("Enter n:");
        int n = sc.nextInt();

        for (int i = 1; i <=2*n-1; i++) {   //rows
            for (int j = 1; j <=2*n-1; j++) {   //spaces
                int a = i, b=j;
                if(i>n) a = 2*n-1;
                if(j>n) b = 2*n-j;
                System.out.print(n+1-Math.min(a,b) + " ");    //K + min(a,b) = n+1   --//K=n+1-min(a,b)  ||min(i,j)-just assume

            }
            System.out.println();

        }
    }
}
//        Enter n:5
//        5 5 5 5 5 5 5 5 5
//        5 4 4 4 4 4 4 4 5
//        5 4 3 3 3 3 3 4 5
//        5 4 3 2 2 2 3 4 5
//        5 4 3 2 1 2 3 4 5
//        5 4 3 2 1 2 3 4 5
//        5 4 3 2 1 2 3 4 5
//        5 4 3 2 1 2 3 4 5
//        5 4 3 2 1 2 3 4 5
*/






       //ARRAY
public class parwati {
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
//        1
//        2
//        3
//        4
//        5
//        6
//        7
//        1 2 3 4 5 6 7



/*
public class parwati {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i <= n-1; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i <= n - 1; i++) {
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
public class parwati {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 68, 5, 7 };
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
public class parwati {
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
public class parwati {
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
public class parwati {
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
public class parwati {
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
public class parwati {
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
//    public static void change(int[] x ){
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
}*/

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



