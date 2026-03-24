package Sorting;
/*
//Merge two array code
public class MergeSortedArray {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void merge(int[] a, int[] b, int[] c){
        int i=0, j=0,k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]){
                c[k++] = a[i++];
            }
            else{
                c[k++] = b[j++];
            }
        while(j<b.length) c[k++] = b[j++];
        while(i<a.length) c[k++] = a[i++];
        }
    }
    public static void main(String[] args) {
        int[] a = {10,30,50,60,80,90};
        int[] b = {21,42,72,78};
        print(a);
        print(b);
        int[] c = new int[a.length+b.length];
        merge(a,b,c);
        print(c);

    }
}
//10 30 50 60 80 90
//21 42 72 78
//10 21 42 72 78 30 50 60 80 90
*/




/*
//Merge Sort
//merged sort techinque--divide and congue-- chhote ko bola ki tum sort hoke aao
public class MergeSortedArray {
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    public static void merge(int[] a, int[] b, int[] c){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while(j<b.length) c[k++] = b[j++];
        while(i<a.length) c[k++] = a[i++];
    }
    public static void mergesort(int[] arr){
        int n = arr.length;
        if(n==1) return;
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];            //this do for odd size array

        //copy pasting
        for(int i=0;i<n/2;i++){            a[i] = arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i] = arr[i+n/2];
        }

        //magic
        mergesort(a);
        mergesort(b);
        //merge these 'a' and 'b'
        merge(a,b,arr);
        //delete a and b   //last nodes this do just for remove space complexity
        a = null; b = null;
    }

    public static void main(String[] args) {
        int[] arr = {80,30,50,20,60,10,70,40};
        print(arr);
        mergesort(arr);
        print(arr);
    }
}
//80 30 50 20 60 10 70 40
//10 20 30 40 50 60 70 80
*/


/*
//INVERSION SORT
//Merge Sort
public class MergeSortedArray {
    static int count;     //making globak variable
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
    //Inversion     time complexity = O(n*logn)
    public static void inversion(int[] a, int[] b){
        int i=0, j=0;
        while(i<a.length && j<b.length){
            if(a[i]>b[j]){
                count += (a.length-i);
                j++;
            }
            else i++;
        }

    }
    public static void merge(int[] a, int[] b, int[] c){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]) c[k++] = a[i++];
            else{   //a[i] > b[j]
        //        count += (a.length-i);        //--> by this only line we get inversion -method 2
                c[k++] = b[j++];
                   }
        }
        while(j<b.length) c[k++] = b[j++];
        while(i<a.length) c[k++] = a[i++];
    }
    public static void mergesort(int[] arr){
        int n = arr.length;
        if(n==1) return;
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        //copy pasting
        for(int i=0;i<n/2;i++){
            a[i] = arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i] = arr[i+n/2];
        }
        //magic
        mergesort(a);
        mergesort(b);
        inversion(a,b);    //for  method 3 commment this line
        //merge these 'a' and 'b'
        merge(a,b,arr);
        //delete a and b   //last nodes this do just for remove space complexity
        a = null; b = null;
    }

    public static void main(String[] args) {
        int[] arr = {80,30,50,20,60,10,70,40};
        print(arr);
        mergesort(arr);
        print(arr);
        System.out.println(count);
    }
}
//80 30 50 20 60 10 70 40
//10 20 30 40 50 60 70 80
//16
*/


/*
//REVERSE PAIRS 493
class Solution {
    static int count;
    //Inversion     time complexity = O(n*logn)
    public static void inversion(int[] a, int[] b){
        int i=0, j=0;
        while(i<a.length && j<b.length){
            if((long)a[i]>((long)2*(long)b[j])){     //
                count += (a.length-i);
                j++;
            }
            else i++;
        }

    }
    public static void merge(int[] a, int[] b, int[] c){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while(j<b.length) c[k++] = b[j++];
        while(i<a.length) c[k++] = a[i++];
    }
    public static void mergesort(int[] arr){
        int n = arr.length;
        if(n==1) return;
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        //copy pasting
        for(int i=0;i<n/2;i++){
            a[i] = arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i] = arr[i+n/2];
        }
        //magic
        mergesort(a);
        mergesort(b);
        inversion(a,b);
        //merge these 'a' and 'b'
        merge(a,b,arr);
        //delete a and b   //last nodes this do just for remove space complexity
        a = null; b = null;
    }

    public static void main(String[] args) {
        int[] arr = {80,30,50,20,60,10,70,40};
        mergesort(arr);
        System.out.println(count);
    }

    public int reversePairs(int[] nums) {
        count = 0;
        mergesort(nums);
        return count;
    }
}
//Input: nums = [1,3,2,3,1]
//Output: 2
//Explanation: The reverse pairs are:
//(1, 4) --> nums[1] = 3, nums[4] = 1, 3 > 2 * 1
//(3, 4) --> nums[3] = 3, nums[4] = 1, 3 > 2 * 1
//Example 2:
//Input: nums = [2,4,3,5,1]
//Output: 3
//Explanation: The reverse pairs are:
//(1, 4) --> nums[1] = 4, nums[4] = 1, 4 > 2 * 1
//(2, 4) --> nums[2] = 3, nums[4] = 1, 3 > 2 * 1
//(3, 4) --> nums[3] = 5, nums[4] = 1, 5 > 2 * 1
*/



/*
//QUICK SORT ALGORITHM       //For each level, n operation are performed TC-O(n)   //Avg Case--> O(n*logn) but there is no extra space used   //Case: Space complexity:  0(N) at max ki calls lagti hai hai   BUT CONSTANT SPACE IS O(1)  Recursive call space  when we call than a variable used
public class MergeSortedArray{                  //Worst Case TC -when arr phle se hi sorted  ho phir bhi check kr rha haiya ya pura unsorteed ho  : The no of level are not logn they are n  Total no of operation ~ n+n-1 + n-1 ....1   =  n(n+1)/2 ~ O(n square) -- T.C  spac eis also O(n)
    //swap function
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static int partition(int[] arr, int lo, int hi){
        int pivot = arr[lo], pivotIdx = lo;
        int smallerCount = 0;     @mahadev55
        //pivot se SMALLER ELEMENT
        for(int i=lo+1;i<=hi;i++){             //i and j jaha same hoga waha se left and right high and low check karenge by lo+sCount
            if(arr[i]<=pivot) smallerCount++;
        }
        int correctIdx = pivotIdx + smallerCount;
        //swap arr[pidx] & arr[cIdx]
        swap(arr,pivotIdx,correctIdx);
        //partiton
        int i = lo, j = hi;
        while(i<correctIdx && j>correctIdx){
            if(arr[i]<=pivot) i++;
            else if(arr[j]>pivot)j--;
            else if(arr[i]>pivot && arr[j]<=pivot){
                swap(arr,i,j);
            }
        }
        return correctIdx;           //correct index return karenge taki correctindex-1=lo or hi kr sake
    }
    public static void quickSort(int[] arr, int lo, int hi){
        if(lo>=hi) return;            //when i and j in the same place
        //pivot (arr[lo] ko sahi jagah rakho
        // & left part me <=pivot
        int idx = partition(arr,lo,hi);
        quickSort(arr,lo,idx-1);
        quickSort(arr,idx+1,hi);
    }
    public static void main(String[] args) {
        int[] arr = {4,9,7,1,2,3,6,5,8};
        int n = arr.length;
        print(arr);
        quickSort(arr,0,n-1);
        print(arr);

    }
}
//4 9 7 1 2 3 6 5 8
//1 2 3 4 5 6 7 8 9
*/


/*
//Randomized Pivot point    --> by randomized worst case is  also O(nlogn)  //space complexity is O(logn)
//instead ps choosing arr[lo as point , we can close arr[lo+hi]\2 as pivot    //take middle index as a pivot e
public class MergeSortedArray{                  //Worst Case TC -when arr phle se hi sorted  ho phir bhi check kr rha haiya ya pura unsorteed ho  : The no of level are not logn they are n  Total no of operation ~ n+n-1 + n-1 ....1   =  n(n+1)/2 ~ O(n square) -- T.C  spac eis also O(n)
    //swap function

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static int partition(int[] arr, int lo, int hi){
        int mid  = (lo+hi)/2;
        int pivot = arr[mid], pivotIdx = mid;
        int smallerCount = 0;      //pivot se SMALLER ELEMENT
        for(int i=lo+1;i<=hi;i++){             //i and j jaha same hoga waha se left and right high and low check karenge by lo+sCount
            if(i==mid) continue;         //i agr mid ho rha hai to continue not need to count itself as a smalleridex
            if(arr[i]<=pivot) smallerCount++;
        }
        int correctIdx = lo + smallerCount;       //in place pivotidex we use lo
        //swap arr[pidx] & arr[cIdx]
        swap(arr,pivotIdx,correctIdx);
        //partiton
        int i = lo, j = hi;
        while(i<correctIdx && j>correctIdx){
            if(arr[i]<=pivot) i++;
            else if(arr[j]>pivot)j--;
            else if(arr[i]>pivot && arr[j]<=pivot){
                swap(arr,i,j);
            }
        }
        return correctIdx;
    }
    public static void quickSort(int[] arr, int lo, int hi){
        if(lo>=hi) return;
        //pivot (arr[lo] ko sahi jagah rakho
        // & left part me <=pivot
        int idx = partition(arr,lo,hi);
        quickSort(arr,lo,idx-1);
        quickSort(arr,idx+1,hi);
    }
    public static void main(String[] args) {
        int[] arr = {4,9,7,1,2,3,6,5,8};
        int n = arr.length;
        print(arr);
        quickSort(arr,0,n-1);
        print(arr);

    }
}
//4 9 7 1 2 3 6 5 8
//1 2 3 4 5 7 6 9 8
*/



/*
//Quick Selective Sort
//Kth Largest Element in an Array
public class MergeSortedArray{
    static int ans;                //ans ke store kr lenge hm
    //swap function
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static int partition(int[] arr, int lo, int hi){
        int mid  = (lo+hi)/2;
        int pivot = arr[mid], pivotIdx = mid;
        int smallerCount = 0;      //pivot se SMALLER ELEMENT
        for(int i=lo;i<=hi;i++){             //i=lo+1...? and j jaha same hoga waha se left and right high and low check karenge by lo+sCount
            if(i==mid) continue;         //i agr mid ho rha hai to continue
            if(arr[i]<=pivot) smallerCount++;
        }
        int correctIdx = lo + smallerCount;       //in place pivotidex we use lo
        //swap arr[pidx] & arr[cIdx]
        swap(arr,pivotIdx,correctIdx);
        //partiton
        int i = lo, j = hi;
        while(i<correctIdx && j>correctIdx){
            if(arr[i]<=pivot) i++;
            else if(arr[j]>pivot)j--;
            else if(arr[i]>pivot && arr[j]<=pivot){
                swap(arr,i,j);
            }
        }
        return correctIdx;
    }
    public static void quickSelect(int[] arr, int lo, int hi,int k){
        if(lo>hi) return;
        if(lo==hi){
            if(lo==k-1) ans = arr[lo];
            return;
        }
        int idx = partition(arr,lo,hi);      //index pe partiton kr ke wo sahi jagah pr hai
        if(idx==k-1){
            ans = arr[idx];
            return;  //return asn
        }
        if(k-1 < idx) quickSelect(arr,lo,idx-1,k);     //left side call
        else quickSelect(arr,idx+1,hi,k);
    }
    public static void main(String[] args) {
        int[] arr = {4,9,1,2,6,5,8};
        int n = arr.length;
        print(arr);
        int k =3;
        ans = -1;             //initialize answer
        quickSelect(arr,0,n-1,k);  //you also put k as a global
//        quickSelect(arr,0,n-1,n-k+1);      //this is for the k largest element        //if k=2 then answer is 2
        System.out.println(ans);

    }
}
//4 9 1 2 6 5 8
//4
*/



/*
//Example 1:
//Input: nums = [3,2,1,5,6,4], k = 2
//Output: 5
//Example 2:
//Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
//Output: 4

//215 Kth Largest Element In an Array
class Solution {
    static int ans;
    public void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public int partition(int[] arr, int lo, int hi){
        int mid  = (lo+hi)/2;
        int pivot = arr[mid], pivotIdx = mid;
        int smallerCount = 0;
        for(int i=lo;i<=hi;i++){
            if(i==mid) continue;
            if(arr[i]<=pivot) smallerCount++;
        }
        int correctIdx = lo + smallerCount;

        swap(arr,pivotIdx,correctIdx);

        int i = lo, j = hi;
        while(i<correctIdx && j>correctIdx){
            if(arr[i]<=pivot) i++;
            else if(arr[j]>pivot)j--;
            else if(arr[i]>pivot && arr[j]<=pivot){
                swap(arr,i,j);
            }
        }
        return correctIdx;
    }
    public void quickSelect(int[] arr, int lo, int hi,int k){
        if(lo>hi) return;
        // if(lo==hi){
        //     if(lo==k-1) ans = arr[lo];
        //     return;
        // }
        int idx = partition(arr,lo,hi);
        if(idx==k-1){
            ans = arr[idx];
            return;  //return ans
        }
        if(k-1 < idx) quickSelect(arr,lo,idx-1,k);
        else quickSelect(arr,idx+1,hi,k);
    }
    public int findKthLargest(int[] arr, int k) {
        ans = -1;
        int n = arr.length;
        quickSelect(arr,0,n-1,n-k+1);
        return ans;
    }


}
*/








