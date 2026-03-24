package Sorting;

import java.util.Arrays;
/*
//check sorted and unsorted
public class basicSorting {
    public static void main(String[] args) {
        int[] arr = {1, 7, 8, 9, 12, 13};
        int n = arr.length;
        boolean flag = true;  //true means sorted
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                flag = false;
                break;
            }
        }
        if (flag == true) System.out.println("Sorted");
        else System.out.println("Unsorted");
    }
}
*/



/*
public class basicSorting {
    public static void main(String[] args) {
        int arr[] = {7,1,2,8,-4};
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        Arrays.sort(arr);          //BuiltIn Sort
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
}
//    7 1 2 8 -4
//   -4 1 2 7 8
*/



/*
//Bubble Sort-1
public class basicSorting {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {3,1,2,5,4};
        int n = arr.length;
        print(arr);
        for(int x =1;x<=n-1;x++){    //loop times for repeating sorting     //x<=4    ---> bubble sort is always work in n-1 passes
            for(int i=0;i<n-1;i++){        //Time Complexity O(n)
                if(arr[i]>arr[i+1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }

            }
        }
        print(arr);
    }
}
//        3 1 2 5 4
//        1 2 3 4 5
*/



/*
//Bubble Sort 2
public class basicSorting {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {3,1,2,5,4};
        int n = arr.length;
        print(arr);
        for(int x =0;x<=n-1;x++){         //x<=4    ---> bubble sort is always work in n-1 passes
            for(int i=0;i<n-1-x;i++){        //Time Complexity O(n)
                if(arr[i]>arr[i+1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }

            }
        }
        print(arr);

    }
}
//        3 1 2 5 4
//        1 2 3 4 5
*/


/*
//Bubble Sort-3 //optimised
public class basicSorting {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {3,1,2,5,4};
        int n = arr.length;
        print(arr);
        for(int x =0;x<=n-1;x++){         //x<=4    ---> bubble sort is always work in n-1 passes
            boolean flag = true;
            for(int i=0;i<n-1-x;i++){        //Time Complexity O(n)
                if(arr[i]>arr[i+1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    flag = false;
                }

            }
//            //check if this pass has sorted or not   ---> now do this in upward in optimised way
//            boolean flag = true;
//            for(int i=0;i<n-1-x;i++){
//                if(arr[i]>arr[i+1]){
//                    flag = false;
//                    break;
//                }
//            }
            if(flag==true) break;
        }
        print(arr);


    }
}
//        3 1 2 5 4
//        1 2 3 4 5
*/



//MOVE Zeros ---> using booble sort
//class Solution {
//    public void moveZeroes(int[] arr) {
//        int noz = 0;
//        int n = arr.length;
//        for(int ele : arr){
//            if(ele==0) noz++;
//        }
//        for(int x=0;x<noz;x++){        //loop of no of zeroes times
//            for(int i=0;i<n-1-x;i++){
//                if(arr[i]==0){
//                    int temp = arr[i];
//                    arr[i] = arr[i+1];
//                    arr[i+1] = temp;
//                }
//            }
//
//        }
//    }
//}


//MOVE Zeros by Arraylist
// class Solution {
//     public void moveZeroes(int[] nums) {
//         ArrayList<Integer> arr = new ArrayList();
//         int noz = 0;
//         for(int ele : nums){
//             if(ele!=0) arr.add(ele);
//             else noz++;
//         }
//         for(int i=1;i<=noz;i++){     //zeros add in last
//             arr.add(0);
//         }
//         for(int i=0;i<nums.length;i++){
//             nums[i] = arr.get(i);
//         }
//     }
// }




/*
//Selection Sort   --->not selection sort
public class basicSorting {
    public static void main(String[] args) {
        int[] arr = {10,-4,20,-6,8};
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        int mindx = -1;
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min = arr[i];
                mindx = i;
            }
        }
        System.out.println(min+" "+mindx);
    }
}
// -6 3    ---> but this is not selection sort
*/

/*
//Selection sort        //T.C =   O(n square)
public class basicSorting{
//    public static void print(int[] arr,int i, int j){
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {10,-4,20,1,-6,8};
        int n=arr.length;
        print(arr);
        //Selection Sort
        for(int i=0;i<n-1;i++){      //n-1 passes
            int min = Integer.MAX_VALUE;
            int mindx = -1;
            for(int j = i;j<n;j++){
                if(arr[j]<min){
                    min = arr[j];
                    mindx = j;
                }
            }
            // swap arr[i] and arr[mindx]           swap(arr,i,mindx);
            int temp = arr[i];
            arr[i] = arr[mindx];
            arr[mindx] = temp;
        }
        print(arr);
    }
}
//       10 -4 20 1 -6 8
//       -6 -4 1 8 10 20
*/



//Sort a given array in decreasing order using bubble sort  ar{3,1,2,5,4}--> {5,4,3,2,1}





//Sort a given Array in increasing order using selection sort, but in each pass,put the kth maximum elements element at the right position   --->min in left ke jagah pr we swap max in rigth





/*
//Insertion Sort Algorithm
public class basicSorting{
    //    public static void print(int[] arr,int i, int j){
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void swap(int [] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {10,-4,20,7,-6,8};
        int n=arr.length;
        print(arr);
//        //Inserton sort
//        for(int i=1;i<n;i++){      //n-1 passes     i=0  to i<n-1 se better h but same h i=1 to i<n
//            for(int j = i;j>=1;j--){    //j>=1   tha j>=0 nhi j-- because we move left side  j>=1 && arr[j-1];j--)
//                if(arr[j]<arr[j-1])                                                   //no need to write if |above line is write
//                    swap(arr,j,j-1);     //agar wo aisa nhi hua means ki wo sorted hai so else break
//                else break;
//            }
//        }

        //Inserton sort -2
        for(int i=1;i<n;i++){
            int j = i;
            while (j >= 1 && arr[j] < arr[j - 1]) {
                swap(arr, j, j - 1);
                j--;
            }
        }
        print(arr);
    }
}
//  10 -4 20 7 -6 8
//  -6 -4 7 8 10 20

*/



//Majority Element
//class Solution {
//    public int majorityElement(int[] nums) {
//         //2 2 1 1 1 2 2
//         //sort ->1 1 1 2 2 2 2
//         //then 7/2 is majority element
//     Arrays.sort(nums);                             //BuiltIn sort in better than 3 sort-->O(n*logn)
//     return nums[nums.length/2];

//     }
// }



/*
//TransformArray
public  class basicSorting {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {40,12,78,34,100,57,23};
        int n = arr.length;
        //            3, 0, 5, 2, 6, 4, 1
        print(arr);
        int x=0;
        for(int i=0; i<n;i++){
            int min = Integer.MAX_VALUE;
            int mindx = -1;
            for(int j=0;j<n;j++){
                if(arr[j]<min && arr[j]>0){
                    min = arr[j];
                    mindx = j;
                }
            }
            arr[mindx] = x;
            x--;
        }
        print(arr);
//        for(int ele : arr){     //for ele  ki help se hm print kr sakte h modify nhi kr skte h uske liye square bracket ki jarurat hoti hai
//            ele *= -1;
        for(int i=0;i<n;i++){
            arr[i] *= (-1);
        }
        print(arr);
    }
}
//        40 12 78 34 100 57 23
//        -3 0 -5 -2 -6 -4 -1
//        3 0 5 2 6 4 1
*/



//BestTimeTOBUYAndSellStock
public  class basicSorting {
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

















