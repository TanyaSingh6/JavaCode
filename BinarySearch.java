package Sorting;
/*
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {10,23,46,89,91,107,140,264};
        int n = arr.length;
        int target = 46;
        int lo = 0, hi = n-1;
        boolean flag = false;     //false means not present
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]==target){
                flag = true; break;
            }
            else if(arr[mid]>target) hi = mid - 1;
            else if(arr[mid]<target) lo = mid +1;
        }
        if(flag==true) System.out.println("Target present");       //Target present
        else System.out.println("Target not found");
    }
}
*/

//Binary Search
//class Solution {
//    public int search(int[] arr, int target) {
//        int n = arr.length;
//        int lo = 0, hi = n-1;
//        while(lo<=hi){
//            int mid = (lo+hi)/2;
//            if(arr[mid]==target) return mid;
//            else if(arr[mid]>target) hi = mid -1;
//            else lo = mid + 1;
//        }
//        return -1;
//
//    }
//}


/*//Lower bound
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {10,23,46,46,91,97,97,140,264};
        int n = arr.length;
        int target = 50;
        int lb = n;
        int lo = 0, hi = n-1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>=target){        //in upperbound if(arr[mid]>target){
                lb = Math.min(lb,mid);    //lb = 8=3=2;   Tc=O(log n)  //lo is greater than hi loop is break
                hi = mid-1;
            }
            else lo = mid + 1;
        }
        System.out.println(lb);

    }
}
//answer-4
*/



/*
//Given a sorted array and an integer 'x', find the upper bound of x....ub is the max idx such that arr[idx]>x
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {10,23,46,46,91,97,97,140,264};
        int n = arr.length;
        int target = 46;
        int ub = n;
        int lo = 0, hi = n-1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>target){
                ub = Math.min(ub,mid);    //lb = 8=3=2;   Tc=O(log n)  //lo is greater than hi loop is break
                hi = mid-1;
            }
            else lo = mid + 1;
        }
        System.out.println(ub);

    }
}
*/



//Find First and Last Position of Element in Sorted Array.    --->form count type ques lp-bp+1 = count
/*
class Solution {
    public int[] searchRange(int[] arr, int target) {
        int[] ans = {-1,-1};         //new int[2];
        int n = arr.length;

        //first check if element is present
        int lo = 0, hi = n-1;
        boolean flag = false;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]==target){
                flag = true;
                break;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            m                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     ][]        }
            else if(arr[mid]>target) hi = mid - 1;
            else if(arr[mid]<target) lo = mid + 1;
        }
        if(flag==false) return ans;

        //now find lower bound
        lo = 0; hi = n-1;
        int lb = n;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>=target){
                lb = Math.min(lb,mid);
                hi = mid-1;
            }
            else lo = mid+1;
        }
        ans[0] = lb;

        //now find upper bound
        lo = 0; hi = n-1; m
        int ub = n;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>target){         //for upper bound
                ub = Math.min(ub,mid);
                hi = mid - 1;
            }
            else lo = mid + 1;
        }
        ans[1] = ub-1;
        return ans;
    }
}
*/


/* //Peak index in a mountain Array
class Solution{
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int lo = 1, hi = n-2;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1])
                return mid;
            else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1])
                lo = mid + 1;
            else if(arr[mid]<arr[mid-1] && arr[mid]>arr[mid+1])
                hi = mid - 1;

        }
        return 57429;
    }
}

*/


// class Solution {          //not a correct way to dot this ques but answer come 
//     public int peakIndexInMountainArray(int[] arr) {
//         int n= arr.length;
//         for(int i=1;i<n-2;i++){
//             if(arr[i]>arr[i-1] && arr[i]>arr[i+1]) return i;
//         }
//         return 57429;
//     }
// }


//Sqrt(x)
//METHOD-1
//class Solution {
//     public int mySqrt(int x) {
//         return (int)(Math.sqrt(x));      //newton raphson method

//     }
// }



//Method-2
//class Solution{
//    public int mySqrt(int x){
//        long lo =0, hi = (long)x;
//        while(lo<=hi){
//            long mid = lo + (hi-lo)/2;
//            if(mid*mid==(long)x) return (int)mid;
//            else if(mid*mid>(long)x) hi = mid-1;
//            else lo = mid+1;
//
//        }
//        return (int)hi;
//    }
//}

//Input: x = 4
//Output: 2
//Explanation: The square root of 4 is 2, so we return 2.


//OR

////class Solution{
////    public int mySqrt(int x){
////        int lo =0, hi = x;
////        while(lo<=hi){
////            int mid = lo + (hi-lo)/2;
////            if(mid==x/mid) return mid;
////            else if(mid>x/mid) hi = mid-1;
////            else lo = mid+1;
////
////        }
////        return hi;
////    }
////}



//Search in Rotated Sorted Array
//Method 1
/*
class Solution {
    public int bs(int[] arr, int lo, int hi, int target){
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]==target) return mid;
            else if(arr[mid]>target) hi = mid-1;
            else lo = mid+1;
        }
        return -1;
    }
    public int search(int[] arr, int target) {
        //find pivot
        int n = arr.length;
        if(n<=2){
            for(int i=0;i<n;i++){
                if(arr[i]==target) return i;
            }
            return -1;
        }
        int lo = 1, hi = n-2;    //pivot never in last and end
        int p = -1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                p = mid; break;
            }
            else if(arr[mid]<arr[mid-1] && arr[mid]<arr[mid+1]){
                p = mid-1; break;  //if some element is less than from left and rihgt both to uske piche walo ko pivot maan lo ---3 0 2 examples let pivot is the largest number
            }
            else if (arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
                if(arr[mid]>arr[n-1]) lo = mid + 1; //3 4 5 6 7 0 1 2  if 6 is largest then 2 means 6 ke piche 6 se chotte honge  //so compare 6 to arr end element
                else hi = mid-1;//if n-1 is greater
            }
        }
        if(p==-1){    //array was never rotated
            return bs(arr,0,n-1,target);
        }
        int left = bs(arr, 0, p - 1, target);
        if(left != -1) return left;
        int right =  bs(arr, p, n - 1, target);
        return right;
    }
}
*/




/*
//Method 2
class Solution {
    public int search(int[] arr, int target) {
        int n = arr.length;
        int lo = 0, hi = n - 1;
        while (lo <= hi) {
            int mid = lo + (hi-lo)/2;
            if (arr[mid] == target) return mid;

            // Right half is sorted
            if (arr[mid] <= arr[hi]) {
                if (target > arr[mid] && target <= arr[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            // Left half is sorted
            else {
                if (target >= arr[lo] && target < arr[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }
        return -1;
    }
}
*/




/*
//Find K Closet Elements
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new ArrayList<>();
        int n = arr.length;
        if(x<arr[0]){     //if x is smaller than 0 then return starting 4 elements
            for(int i=0;i<k;i++){
                ans.add(arr[i]);
            }
            return ans;
        }
        if(x>arr[n-1]){
            for(int i=n-1;i>=n-k;i--){
                ans.add(arr[i]);
            }
            Collections.sort(ans);
            return ans;
        }
        int lb = n;
        int lo = 0, hi = n-1;
        while(lo<=hi){                      //lower bound
            int mid = lo + (hi-lo)/2;
            if(arr[mid]>=x){
                lb = mid;
                hi = mid-1;
            }
            else lo = mid + 1;
        }
        int j = lb, i = lb - 1;      //interate
        while(k>0 && i>=0 && j<n)    //k times add krte rahana hai or k ki value decrease krni hai
        {
            int di = Math.abs(x-arr[i]);  //for absolute answer
            int dj = Math.abs(x-arr[j]);
            if(di<=dj){
                ans.add(arr[i]);
                i--;
            }
            else{
                ans.add(arr[j]);
                j++;
            }
            k--;

        }
        while(i<0 && k>0){       //if i =0 and k is not equal to 0
            ans.add(arr[j]);
            j++;
            k--;
        }
        while(j==n && k>0){
            ans.add(arr[i]);
            i--;
            k--;

        }
        Collections.sort(ans);
        return ans;
    }
}
*/


/* //this is a best method
//Find a smallest Divisior Given a Threshold
class Solution {
    public int smallestDivisor(int[] arr, int t) {
        int n = arr.length;
        int mx = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            mx = Math.max(mx,arr[i]);
        }
        int d = 1;
        int lo = 1, hi = mx;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            int sum = 0;
            for(int i=0;i<n;i++){
                if(arr[i]%mid==0) sum += arr[i]/mid;
                else sum += arr[i]/mid + 1;
            }
            if(sum<=t){
                d = mid;
                hi = mid - 1;
            }
            else lo = mid + 1;
        }
        return d;
    }
}
*/



/*
//Method 2
 class Solution {    //time complexity
     public int smallestDivisor(int[] arr, int t) {  //t = threshold
         int n = arr.length;
         int mx = Integer.MIN_VALUE;
         for(int i=0;i<n;i++){
             mx = Math.max(mx,arr[i]);
         }
         int d;
         for(d=1;d<=mx;d++){
             int sum = 0;
             for(int i=0;i<n;i++){
                 if(arr[i]%d==0)sum += arr[i]/d;
                 else sum += arr[i]/d+1;

             }
             if(sum<=t) return d;
         }
         return d;
//in boolean time complexity O(n*logmx)
     }
 }
*/



/*
import java.util.*;

public class BinarySearch {
    public static int upperBound(ArrayList<Integer> arr, int n, int x) {
        int low = 0, high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = (low + high) / 2;
            // maybe an answer
            if (arr.get(mid) > x) {
                ans = mid;
                // look for smaller index on the left
                high = mid - 1;
            } else {
                low = mid + 1; // look on the right
            }
        }
        return ans;
    }

    public static int lowerBound(ArrayList<Integer> arr, int n, int x) {
        int low = 0, high = n - 1;
        int ans = n;
        while (low <= high) {
            int mid = (low + high) / 2;
            // maybe an answer
            if (arr.get(mid) >= x) {
                ans = mid;
                // look for smaller index on the left
                high = mid - 1;
            } else {
                low = mid + 1; // look on the right
            }
        }
        return ans;
    }

    public static int[] firstAndLastPosition(ArrayList<Integer> arr, int n, int k) {
        int lb = lowerBound(arr, n, k);
        if (lb == n || arr.get(lb) != k) return new int[] { -1, -1};
        int ub = upperBound(arr, n, k);
        return new int[] {lb, ub - 1};
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(new Integer[] {2,4,4,4,5,5,6,6,6,6,9}));
        int n = 10, k = 6;
        int[] ans = firstAndLastPosition(arr, n, k);
        System.out.println("The first and last positions are: "
                + ans[0] + " " + ans[1]);
    }
}
*/


/*
import java.util.Random;
import java.util.Scanner;

class Game{                                  //create a game
    public int number;
    public int inputNumber;
    public int noOfGuesses = 0;

    public int getNoOfGuesses() {
        return noOfGuesses;
    }

    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }

    Game() {
        Random rand = new Random();
        this.number = rand.nextInt(100);
    }
    void takeUserInput() {
        System.out.println("Guess the number");
        Scanner sc =  new Scanner(System.in);
        inputNumber = sc.nextInt();


    }
    boolean isCorrectNumber(){
        if(inputNumber==number) {
            noOfGuesses++;
            System.out.format("yes you guessed it right, it was %d\nYou guessed it is %d attempts" ,number,noOfGuesses);
            return true;
        }
        else if(inputNumber<number) {
            System.out.println("too low..");
        }
        else if(inputNumber>number) {
            System.out.println("too high..");
        }
        return false;
    }
    //  Guess the number
    //  2
    //too low..
    //  false
}

public class BinarySearch{
    public static void main(String[] args) {
        Game g = new Game();
        boolean b=false;
        while(!b) {
            g.takeUserInput();
            b = g.isCorrectNumber();
            System.out.println(b);
        }

    }
}
*/

/*
class BinarySearch {

    // Main Driver Method
    public static void main(String[] args)
    {
        // Declaring and initializing integer variable
        int num = 10;

        // Checking if number is even or odd number
        // via remainder
        if (num % 2 == 0) {

            // If remainder is zero then this number is even
            System.out.println("Entered Number is Even");
        }

        else {

            // If remainder is not zero then this number is
            // odd
            System.out.println("Entered Number is Odd");
        }
    }
}
*/

/*
public static void main(String[] args) {
        int[] arr1 = new int[] { 1, 2, 3, 4, 5, 6 };
        int[] arr2 = new int[] { 5, 6, 7, 8 };
        boolean contains = false;
        List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    contains = true;
                    break;
                }
            }
            if(!contains){
                list.add(arr1[i]);
            }
            else{
                contains = false;
            }
        }
        System.out.println(list);

    }
 */





/*  Important  SEARCH IN ROTATED ARRAY
class Solution{
    public int search(int[] arr, int target) {
        int n = arr.length;
        int lo = 0, hi = n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] <= arr[hi]) {
                if (target > arr[mid] && target <= arr[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            else {
                if (target >= arr[lo] && target < arr[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }
        return -1; // Target not found.
    }
}
*/



/*
class Solution {

    // Binary search function to find the target in a sorted array
    public int bs(int[] arr, int lo, int hi, int target) {
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] == target) {
                return mid;  // Target found at mid index
            } else if (arr[mid] > target) {
                hi = mid - 1;  // Narrow search to left half
            } else {
                lo = mid + 1;  // Narrow search to right half
            }
        }
        return -1;  // Target not found
    }

    public int search(int[] arr, int target) {
        int n = arr.length;

        if (n <= 2) {  // If the array has 2 or fewer elements, search linearly
            for (int i = 0; i < n; i++) {
                if (arr[i] == target) {
                    return i;
                }
            }
            return -1;  // Target not found
        }

        // Find the pivot point where rotation happens
        int lo = 0, hi = n - 1;
        int p = -1;

        // Binary search to find the pivot
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            // Check if mid is the pivot point
            if (mid > 0 && mid < n - 1 && arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                p = mid;  // Pivot found
                break;
            } else if (mid > 0 && arr[mid] < arr[mid - 1]) {
                p = mid - 1;  // Found pivot at mid-1    // means jo mid h uske ek piche ek piche wala pivot hoga //pivot is the largest element
                break;
            } else if (arr[mid] > arr[hi]) {
                lo = mid + 1;  // Pivot is in the right half
            } else {
                hi = mid - 1;  // Pivot is in the left half
            }
        }

        // If no pivot is found, the array is not rotated, perform regular binary search
        if (p == -1) {
            return bs(arr, 0, n - 1, target);
        }

        // Search in the left half of the array (from 0 to p)
        int left = bs(arr, 0, p, target);
        if (left != -1) return left;

        // If not found in left half, search in the right half (from p+1 to n-1)
        return bs(arr, p + 1, n - 1, target);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test case 1: Rotated sorted array
        int[] arr1 = {4, 5, 6, 7, 0, 1, 2};
        int target1 = 0;
        System.out.println("Index of target " + target1 + " in arr1: " + solution.search(arr1, target1));

        // Test case 2: Array with no rotation
        int[] arr2 = {1, 2, 3, 4, 5, 6};
        int target2 = 4;
        System.out.println("Index of target " + target2 + " in arr2: " + solution.search(arr2, target2));

    }
}
*/