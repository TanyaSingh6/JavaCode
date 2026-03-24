package HashMap;

import java.util.HashMap;
import java.util.HashSet;


/*
public class HashSets {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();        //Integer is a rapclass
        //Insert Time Complexity -- O(1)
        set.add(20);
        set.add(100);
        set.add(10);
        System.out.println("Size is " + set.size());                    //give the set size
        set.add(-8);         //in set when we try to print element it print in Random Order
        System.out.println(set);                       //TC - O(N)
        //Search - true/False  -- time complexity - O(1)
        System.out.println(set.contains(100));        //true ---- means 100 present in the set
        set.add(50);
        System.out.println(set.contains(50));
        set.remove(-8);
        System.out.println(set);

        Object[] arr = set.toArray();         //datatype object ka array rakhna
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();


    }
}
//Size is 3
//[20, 100, -8, 10]
//true
//true
//[50, 20, 100, 10]
*/


/*
//Iterate in Hashset
public class HashSets {
    public static void main(String[] args) {
//        HashSet<Integer> s = new HashSet<>();
//        int[] arr = {4, 9, 2, 6, 4, 8, 1};
//        for (int ele : arr) {
//            System.out.print(ele + " ");
//        }
//        System.out.println();


        HashSet<Integer> set = new HashSet<>();
        set.add(20);
        set.add(100);
        set.add(10);
        set.add(-8);
        set.add(200);
        for (int ele : set) {         //by this we can iterate in set
            System.out.print(ele + " ");
//            set.add(1);     --> give error
//            set.remove(ele);   --> give error if we try to print every element
        }
        System.out.println();
    //    set.clear();
        System.out.println(set);       // -->set.clear clear all element     --->  []
        set.add(20);                   //if 20 is aleady present in set than there is no changes
        System.out.println(set);

    }
}
//20 100 -8 200 10
//[20, 100, -8, 200, 10]
//[20, 100, -8, 200, 10]
*/


/*
public class HashSets {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Mahadev");
        set.add("Parwati");
        set.add("Tanya");      //in hashset occurance of every element is 1.
        set.add("Khushi");
        set.add("Tanya");
//        set.remove("Tanya");    //[Mahadev, Parwati, Khushi] 3

        System.out.println(set+" "+set.size());
    }
}
//[Tanya, Mahadev, Parwati, Khushi] 4
*/


/*
//Count Number Of District Integer After Reverse Operations  -- 2442
class Solution {
    public int countDistinctIntegers(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){           //travel in array
            set.add(nums[i]);
            set.add(reverse(nums[i]));

        }
        return set.size();

    }
    public int reverse(int n){
        int r = 0;
        while(n!=0){
            r = r*10 + n%10;     //first r ko 10 se multiply krte hai phir then add n last digits
            n /= 10;
        }
        return r;
    }
}
*/



/*
//Find Maximum Number of String Pairs    //distincts elements
class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        HashSet<String> set = new HashSet<>();
        int count = 0;
        for(int i=0;i<words.length;i++){
            String rev = reverse(words[i]);     //reverse of words
            if(set.contains(rev)){      //rev contain karenge to count ++
                count++;
                set.remove(rev);
            }
            else set.add(words[i]);    //add kr denge set me
        }
        return count;

    }
    public String reverse(String s){
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();      //StringBUILDER  to String
    }
}
*/








