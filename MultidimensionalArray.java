package array;

/* //Mahadev
public class MultidimensionalArray {
    public static void main(String[] args) {
        int[][] grid = new int[3][3];                     //you give also array name
        //10 20 30
        //40 50 90
        //70 80 90
        grid[0][0] = 10;                                  //like array they have also a default value
        grid[0][1] = 20;
        grid[0][2] = 30;
        System.out.println(grid[2][2]);     //0  --deafault value 0 just like array because not intialise  but in c & c++ lang give garbage
        System.out.println(grid[0][1]);
    }
}
*/


/*
public class MultidimensionalArray {
    public static void main(String[] args) {
         int[] a = {4, 7, 2, 8};
         for(int ele:a){
             System.out.print(ele+" ");
         }
        System.out.println();

         // 1 2 3
         // 4 5 6
//        int[][] b ={{1, 2, 3},{4,5,6}};
//        for(int[] ele : b){
//            System.out.println(ele);
////                    [I@1d81eb93    --give address
////                    [I@7291c18f
//        }
        int[][] b = {{1,2,3},{4,5,6}};
        for(int[] ele : b){      //in b have two array  --print 2D Array by this way
            for(int x : ele){
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
}
//   1 2 3
//   4 5 6
*/


/*
import java.util.Scanner;


//Traversal through 2D Array
public class MultidimensionalArray {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        int m = arr.length;    //give length of no of rows/lines //3
        int n = arr[0].length;   //no of cols  //3  --you also write arr[1].length
        System.out.println(m);
        System.out.println(n);

        //arr[0][0] = 9;

        //input
        for(int i=0;i<3;i++){            //rows
            for(int j=0;j<3;j++){        //cols
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        //output of two dimensional array
        for(int i=0;i<3;i++){            //rows
            for(int j=0;j<3;j++){        //cols
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
//    0 0 0   ---deafault value if we not take any value
//    0 0 0
//    0 0 0


//1 2 3 4 5 6 7 8 9  --input
//
//        1 2 3
//        4 5 6
//        7 8 9
*/

/*
import java.util.Scanner;

//Program to store roll numbers and marks obtained by Students in 2D Array
public class MultidimensionalArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[4][2];
        for(int i=0;i<4;i++){
            for(int j=0;j<2;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<4;i++){
            for(int j=0;j<2;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
//        1    --input
//        99
//        2
//        98
//        3
//        89
//        4
//        99
//        1 99 --output
//        2 98
//        3 89
//        4 99
*/


//Program to find the largest element in a 2D Array
public class MultidimensionalArray {
    public static void main(String[] args) {
        int[][] arr = {{1,5,6},{2,-9,30},{5,10,3}};
        int mx = Integer.MIN_VALUE;
        int m = arr.length;
        int n = arr[0].length;
        for(int i=0; i<m; i++){
            for(int j=0;j<n;j++){
                mx = Math.max(mx,arr[i][j]);
            }
        }
        System.out.println(mx);         //30
    }
}


/*
//print sum of all the element of a 2D matrix
public class MultidimensionalArray {
    public static void main(String[] args) {
        int[][] arr = {{1,5,6},{2,-9,30},{5,10,3}};
        int m = arr.length;
        int n = arr[0].length;
        int sum = 0;
        for(int i=0; i<m; i++) {
            for (int j = 0; j < n; j++) {
                sum += arr[i][j];

            }
        }
        System.out.println(sum);   //53
    }
}
*/


/*
//Add two matrices
public class MultidimensionalArray {
    public static void main(String[] args) {
        int[][] a = {{1,9,2},{8,5,6},{4,8,9}};
        int[][] b = {{9,3,7},{8,6,5},{2,4,1}};
        int m = a.length;
        int n = b[0].length;
        int[][] res = new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                res[i][j] = a[i][j] + b[i][j];
            }
        }
        for(int i = 0; i < m;i++){
            for(int j = 0;j < n;j++){
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }
    }
}
//    10 12 9
//    16 11 11
//    6 12 10
*/


/*
//Print the transpose of the matrix enter by the user and store the new array
public class MultidimensionalArray {
    public static void main(String[] args) {
        int[][] arr = {{1,2},{3,4},{5,6}};
        int m = arr.length, n = arr[0].length;
//        for(int i=0;i<m;i++){
//            for(int j=0;j<n;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//        }

//        //col wise print
//        for(int j=0;j<n;j++){
//            for(int i=0;i<m;i++){    //cols
//                System.out.print(arr[i][j]+" ");   //rows --Method1
//            }
//            System.out.println();
//        }
//        System.out.println();

        //sorting  Method 2
        int[][] transpose = new int[n][m];
        for (int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                transpose[i][j] = arr[j][i];
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }
    }
}
//   1 3 5
//   2 4 6
*/


/*
//Square matix transpose ---- Roatate the matrix by 90 degrees clockwise
public class MultidimensionalArray {
    public static void print(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int m = arr.length;
        int n=arr[0].length;
        print(arr);
        //transposing
        for(int i=0; i<m; i++){
            for(int j=0; j<i; j++){    //--also write j<=i
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        print(arr);
        //Rotate -> reverse each row
        for(int i = 0; i<n; i++){
            int a = 0, b = m-1;
            while(a<=b) {
                int temp = arr[i][a];
                arr[i][a] = arr[i][b];
                arr[i][b] = temp;
                a++;
                b--;
            }
        }
        print(arr);

    }
}
//        1 2 3
//        4 5 6
//        7 8 9
//
//        1 4 7
//        2 5 8
//        3 6 9
//
//        7 4 1
//        8 5 2
//        9 6 3
*/


/* Print Matrix In Waveform
//Print the matrix in wave form
public class MultidimensionalArray {
    public static void print(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int m = arr.length;
        int n=arr[0].length;
        print(arr);
        //wave print -> row wise (alternate)
        for(int i=0; i<m;i++){
            if(i%2==0){       //even me normal loop chalega
                for(int j=0; j<n;j++){
                    System.out.println(arr[i][j]+" ");
                }
            }
            else{
                for(int j = n-i;j>=0; j--){         //in the case of odd
                    System.out.print(arr[i][j]+" ");
                }
            }
        }
    }
}          //1 2 3 6 5 7 8 9 --->answer
*/


/*
//Print Matrix In Spiral Form
public class MultidimensionalArray {
    public static void print(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3,4,5}, {6,7,8,9,10}, {11,12,13,14,15}};
        int m = arr.length;
        int n = arr[0].length;
        print(arr);

        //spiral print
        int minr = 0, maxr = m-1;
        int minc = 0, maxc = n-1;
        while(minr<=maxr && minc<=maxc){
            //left to right
            for(int j = minc;j<=maxc;j++){
                System.out.print(arr[minr][j]+" ");
            } minr++;
            //top to bottom
            if(minr>maxr|| minc>maxc) break;
            for(int i = minr; i<=maxr;i++){
                System.out.print(arr[i][maxc]+" ");
            } maxc--;
            //right to left
            if(minr>maxr || minc>maxc) break;
            for(int j=maxc;j>=minc;j--){
                System.out.print(arr[maxr][j]+" ");
             } maxr--;
            // top to bottom
            if(minr>maxr|| minc>maxc) break;
            for(int i=maxc;i>=minr;i--){
                System.out.print(arr[i][minc]+" ");
            } minc++;
        }
    }
}
//        1 2 3 4 5
//        6 7 8 9 10
//        11 12 13 14 15
*/

/*
import java.util.ArrayList;
import java.util.List;




//2D ArrayList
//Basic STL functions of ArrayList part
public class MultidimensionalArray {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>();         //List<Integer> a = new ArrayList(m) --> m=4 it s create 4 size of arraylist
        a.add(10);
        a.add(20);
        a.add(30);
        List<Integer> b = new ArrayList<>();
        b.add(40);
        b.add(50);
        List<Integer> c = new ArrayList<>();
        List<Integer> d = new ArrayList<>();
        d.add(60);
        List<List<Integer>> l = new ArrayList<>();
        l.add(a);
        l.add(b);
        l.add(c);
        l.add(d);

//        System.out.println(l.get(1).get(1));   //50     // first row ka get first element  if we try to get second element then its give error because it not exit
//        System.out.println(a);                       //[10, 20, 30]


//        for (int i = 0; i < l.size(); i++) {    //Method second to print
//            List<Integer> x = l.get(i);   //ek ek kr ke sari arraylist is x me dal dungi
//            for (int j = 0; j < x.size(); j++) {
//                System.out.print(x.get(j) + " ");
//            }
//            System.out.println();
//        }

//METHOD 3
        for (int i = 0; i < l.size(); i++) {
            for (int j = 0; j < l.get(i).size(); j++) {          //IN PLACE OF x=l.get(i)
                System.out.print(l.get(i).get(j) + " ");
            }
            System.out.println();
        }
 //       l.clear();          //get()  //size()    //isEmpty()       //Contains()   //indexOf()   //toArray

//        10 20 30
//        40 50
//
//        60


//        for(int i=0;i<l.size();i++){
//            System.out.print(a.get(i)+" ");            //10 20 30
//        }


//        for(int i=0;i<l.size();i++){     // method 1 to print
//            System.out.println(l.get(i));
//        }
    }

}
//        [10, 20, 30]
//        [40, 50]
//        []
//        [60]
*/


//Pascal triangle
//Given an Integer 'numRows',  generate Pascal's triangle
//class Solution {
//    public List<List<Integer>> generate(int n) {    //numRows=n
//        List<List<Integer>> ans = new ArrayList<>();
//        for(int i=0;i<n;i++){
//            List<Integer> l = new ArrayList<>();
//            for(int j=0;j<=i;j++){
//                l.add(1);
//            }
//            ans.add(l);
//        }                             //l.get(2).get(1) --> print a particular ELEMENT    --->Ex
//        for(int i=2;i<n;i++){
//            for(int j=1;j<=i-1;j++){          //j<=i-1 because    4 se 4 tak ja rha h or 4 elements me 1 hi hoga
//                ans.get(i).set(j,ans.get(i-1).get(j) + ans.get(i-1).get(j-1));    //set use in place of get value aldreay exist and we have to chande the value so we use set
//            }
//                                                                     //l.get(i).get(j) = l.get(i-1).get(j) + l.get(i-1).get(j-1);    //i-1---> one row in backwards
//        }
//        return ans;
//
//    }
//}




//2nd Way to  print pascal triangle
//class Solution {
//    public List<List<Integer>> generate(int n) {    //numRows=n
//        List<List<Integer>> ans = new ArrayList<>();
//        for(int i=0;i<n;i++){
//            List<Integer> l = new ArrayList<>();
//            for(int j=0;j<=i;j++){
//                if(j==0 || j==i) l.add(1);
//                else{
//                    l.add(ans.get(i-1).get(j) + ans.get(i-1).get(j-1));
//
//                }
//            }
//            ans.add(l);
//        }
//        return ans;
//
//    }
//}

//1
//1 1
//1 2 1
//1 3 3 1
//1 4 6 4 1
//1 5 10 10 5 1


/*   //Method 2
//Mulitiplication of two matrices given by the user.
public class MultidimensionalArray {
    public static void print(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[][] a = {{1,2,1},{2,1,2}};
        int[][] b = {{1,0,1,2},{2,1,0,0},{0,3,1,1}};
        if (a[0].length!=b.length){
            System.out.println("Multiplication not possible");
        }
        else{
            int[][] c = new int[a.length][b[0].length];
            for(int i=0;i<c.length;i++){
                for(int j=0;j<c[0].length;j++){
                 //   c[i][j] = a[i][0]*b[0][j] + a[i][0]*b[0][j] + a[i][2]*b[2][j] +...;   //01  00 01 01 11 02 21
                    for(int k=0;k<b.length;k++){
                        c[i][j] += a[i][k]*b[k][j];      //k is use so so we teverse the loop
                    }
               //     System.out.print(c[i][j]+" ");
                }
              //  System.out.println();
            }
            print(a);
            print(b);
            print(c);
        }
    }
}
//    5 5 2 3
//    4 7 4 6


//        1 2 1  --answer
//        2 1 2
//
//        1 0 1 2
//        2 1 0 0
//        0 3 1 1
//
//        5 5 2 3
//        4 7 4 6
*/



//Hint --- 100000 > 001111   make sur that every element must be 1
//Score after flipping matrixclass Solution {   //means cahnge 0 to 1 and 1 to 0   in binary --1000--12  1010 -- 10  1100 --12   sum of 12+10+12  we want to find the highest number
//    public int matrixScore(int[][] arr) {
//        int m = arr.length, n = arr[0].length;
//        //put 1 at the position of every row
//        for(int i=0;i<m;i++){
//            if(arr[i][0]==0){      //flip that row
//                for(int j=0;j<n;j++){
//                    if(arr[i][j]==0) arr[i][j] = 1;      //on 1st place 0 than change to 1
//                    else arr[i][j] = 0;
//                }
//
//            }
//        }
//        //flip those columns where (no of 0s > no of 1s)   //flip than column which have the maximum number of 0's
//        for(int j=1;j<n;j++){
//            int noOfZeores = 0, noOfOnes = 0;
//            for(int i=0;i<m;i++){
//                if(arr[i][j]==0) noOfZeores++;
//                else noOfOnes++;
//            }
//            if(noOfZeores>noOfOnes){       //flip that columns
//                for(int i=0;i<m;i++){
//                    if(arr[i][j] == 0) arr[i][j] = 1;
//                    else arr[i][j] = 0;
//                }
//            }
//
//        }
//        // calculate the score     //0 1 2 3 --2 power0 + 2 power1---soon 1*2power3+ 0*2power2 + 0*2 power 1...soon in which line have a maximum number of 0        111 + 1 101+  1 101 + 1 111 = 100111 ---32 + 4+ 2+ 1 =39 if even one then the last element is Zero
//        int score = 0;
//        int x = 1;
//        for(int j=n-1;j>=0;j--){       //columns to 1st columns
//            for(int i=0;i<m;i++){    //rows
//                score += (arr[i][j]*x);
//            }
//            x*=2;
//        }
//        return score;
//    }
//
//}


//Search a 2D Matrix
//class Solution {
//    public boolean searchMatrix(int[][] arr, int target) {
//        int m = arr.length, n = arr[0].length;
//        for(int i=0;i<m;i++){
//            for(int j=0;j<n;j++){
//                if(arr[i][j]==target) return true;
//            }
//        }
//        return false;
//
//    }
//}


/*
//Method 1 --O(mn)
class Solution {
    public void setZeroes(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        int[][] helper = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                helper[i][j] = arr[i][j];

            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(helper[i][j] == 0){
                    // set the ith row and jth col to 0 in arr
                    for(int b=0;b<n;b++){
                        arr[i][b] = 0;
                    }
                    for(int a=0;a<m;a++){
                        arr[a][j]=0;
                    }
                }
            }
        }
    }
}
*/


/*
//method2--optimised   O(m+n)
class Solution {
    public void setZeroes(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        boolean[] row = new boolean[m];
        boolean[] col = new boolean[n];
        // marking the particular row and col
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j] == 0){
                    row[i] = true;
                    col[j] = true;
                }
            }
        }
        //set the 'true' rows to 0
        for(int i=0;i<m;i++){
            if(row[i]==true){
                for(int j=0;j<n;j++){
                    arr[i][j] = 0;
                }
            }
        }
        //set the 'true' cols to 0
        for(int j=0;j<n;j++){
            if(col[j]==true){
                for(int i=0;i<m;i++){
                    arr[i][j] = 0;
                }
            }
        }

    }
}
*/




/*
//Method -3 using constant extra space
class Solution {
    public void setZeroes(int[][] arr) {
        int m = arr.length, n = arr[0].length;
        boolean zeroRow = false;
        boolean zeroCol = false;
        //check the 0th row
        for(int j=0;j<n;j++){
            if(arr[0][j]==0){
                zeroRow = true;
                break;
            }
        }
        //check the 0th col
        for(int i=0;i<m;i++){     //row
            if(arr[i][0]==0){
                zeroCol = true;
                break;

            }
        }
        //traverse int the submatrix without 0th row & 0th col
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(arr[i][j] == 0){
                    arr[i][0] = 0;
                    arr[0][j] = 0;
                }
            }
        }
        //traverse in the 0th row
        for(int j=1;j<n;j++){
            if(arr[0][j]==0){     //set jth col to 0
                for(int i=1;i<m;i++){    //for col
                    arr[i][j] = 0;
                }
            }
        }
        //transverse in the 0th col
        for(int i=1;i<m;i++){
            if(arr[i][0]==0){
                for(int j=1;j<n;j++){
                    arr[i][j] = 0;
                }
            }
        }
//.............................................................................................
        if(zeroRow==true){   //set the 0th row to 0
            for(int j=0;j<n;j++){
                arr[0][j] = 0;
            }
        }
        if(zeroCol==true){   //set the 0th col to 0
            for(int i=0;i<m;i++){
                arr[i][0] = 0;
            }
        }
    }
}
*/



/*
import java.util.*;
public class MaxValues {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt(); // Number of rows
        int cols = scanner.nextInt(); // Number of columns

        int[][] matrix = new int[rows][cols];

        // Reading the matrix values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }
        scanner.close();
        // Finding and printing the max value in each row
        for (int i = 0; i < rows; i++) {
            int maxVal = Integer.MIN_VALUE;
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] > maxVal) {
                    maxVal = matrix[i][j];
                }
            }
            System.out.print(maxVal + " ");
        }
    }
}
*/