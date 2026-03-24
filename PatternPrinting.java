package array;


/*
 public class PatternPrinting {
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


//import ARRAY.String;    //import array.String;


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









public class PatternPrinting {

}



























