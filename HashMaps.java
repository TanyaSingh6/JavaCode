package HashMap;
import java.util.*;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.TreeSet;
/*
public class HashMaps {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Tanya",100);
        map.put("Khushi",90);    //put add in random order  and if key is alresdy exist then its remove exist key value with the new ket value
        map.put("Abhi",95);
        System.out.println(map+ " "+map.size());      //{Tanya=100, Khushi=90, Abhi=95}   ---> key value
        System.out.println(map.containsKey("Tanya"));
        System.out.println(map.containsValue(95));

        map.put("Tanya",101);         //update the value
        System.out.println(map);
        map.put("Aryan",102);            //in a hashmap dublicate value exist but dublicate key not exist
        System.out.println(map);
        map.put("Arjun",100);            //value same h key different hai to insert ho jayega
        System.out.println(map);
        map.remove("Abhi");
        System.out.println(map+" "+map.size());
        map.remove("Harry");
        System.out.println(map+" "+map.size());      //if values not exist and we try to remove then run not give error
        System.out.println(map.get("Arjun"));   //get by key
    }
}
//{Tanya=100, Khushi=90, Abhi=95} 3
//true
//true
//{Tanya=101, Khushi=90, Abhi=95}
//{Tanya=101, Khushi=90, Aryan=102, Abhi=95}
//{Tanya=101, Khushi=90, Arjun=100, Aryan=102, Abhi=95}
//{Tanya=101, Khushi=90, Arjun=100, Aryan=102} 4
//{Tanya=101, Khushi=90, Arjun=100, Aryan=102} 4
//100
*/



/*
public class HashMaps {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Tanya", 100);
        map.put("Khushi", 90);
        map.put("Abhi", 96);
        map.put("Arjun", 99);
        map.put("Aryan", 99);
        System.out.println(map.get("Tanya"));      //value print of tanya
        for (String ele : map.keySet()) {        //int place of ele you can also write key
            System.out.println(ele + " " +map.get(ele));     //this print all value
        }
        System.out.println();

        for(int val : map.values()){       //only value print from value we not print keys
            System.out.println(val);
        }
        System.out.println();      //this all prints come under collection famework
        for(Object pair : map.entrySet()){
            System.out.println(pair);
        }

        for (Map.Entry<String, Integer> pair : map.entrySet()) {
        System.out.println(pair.getKey() + " -> " + pair.getValue());
        }
        //Tanya -> 100
        //Khushi -> 90
        //Abhi -> 95


    }
}
//100
//Tanya 100
//Khushi 90
//Arjun 99
//Aryan 99
//Abhi 96
//
//100
//90
//99
//99
//96
//
//Tanya=100
//Khushi=90
//Arjun=99
//Aryan=99
//Abhi=96
*/


/*
//Optimize Solution by HashMap
//  2nd Way by the HashMap
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> smap = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char key = s.charAt(i);
            if(smap.containsKey(key)){
                int freq = smap.get(key);
                smap.put(key,freq+1);
            }                                 //after all this in para my hashmap become full
            else smap.put(key,1);            // if it come first time
        }
        HashMap<Character,Integer> tmap = new HashMap<>();
        for(int i=0; i<t.length(); i++){
            char key = t.charAt(i);
            if(tmap.containsKey(key)){
                int freq = tmap.get(key);
                tmap.put(key,freq+1);             //nor travel in t
            }
            else tmap.put(key,1);            // if it come first time
        }
        for(char key : smap.keySet()){
            int val1 = smap.get(key);
            if(!tmap.containsKey(key)) return false;
            int val2 = tmap.get(key);
            if(val1!=val2) return false;
        }
        return true;
    }
}
*/
//Input: s = "anagram", t = "nagaram"
//
//Output: true
//
//Example 2:
//
//Input: s = "rat", t = "car"
//
//Output: false


/*
//Two Sum
class Solution{
    public int[] twoSum(int[] nums, int target){
        int[] ans = {-1,-1};
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int rem = target - nums[i];
            if(map.containsKey(rem)){     //rem present or not
                ans[0] = i;
                ans[1] = map.get(rem);   //if rem present then we find pair and return
                break;
            }
            else map.put(nums[i],i);   //num ko add karenge haahmap me
        }
        return ans;
    }
}
//Input: nums = [2,7,11,15], target = 9
//Output: [0,1]
//Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
//Input: nums = [3,2,4], target = 6
//Output: [1,2]
//Input: nums = [3,3], target = 6
//Output: [0,1]
*/


/*
//TreeSet And TreeMaps                   //in hashmap not sorted but in treemap all is sorted
public class HashMaps {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();        //Integer is a rapclass
        //Insert Time Complexity -- O(1)
        set.add(20);
        set.add(100);
        set.add(10);
        System.out.println("Size is " + set.size());                    //give the set size
        set.add(-8);
        for (int ele : set) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
//Size is 3          //its a balnced binarySearch Tree    //TC-O(n)
//-8 10 20 100
*/



/*
public class HashMaps {
    public static void main(String[] args) {
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("Tanya", 100);
        map.put("Khushi", 90);
        map.put("Abhi", 96);
        map.put("Arjun", 99);
        map.put("aryan", 98);
        for (String key : map.keySet()) {
            System.out.println(key + " " + map.get(key));
        }
    }
}
//Sorted not on the basic of value but on the basic of String  //and on the basic of Capital Albhabet it set on the basic on ASCII value --Capital have smaller ASCII value
//Abhi 96
//Arjun 99
//Khushi 90
//Tanya 100
//aryan 98
*/




/*
//UNIQUE NUMBER OF OCCURANCE ----1207
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : arr){        //element ko hashmap mai dalna hai
            if(map.containsKey(ele)){     //if element present then do this
                int freq = map.get(ele);   //find freq
                map.put(ele,freq+1);         //put in map
            }
            else map.put(ele,1);
        }
        HashSet<Integer> set = new HashSet<>();
        //      for(int val : map.values())      //
        for(int key : map.keySet()){
            int val = map.get(key);
            set.add(val);                 //this line also give answer
        }
        return (map.size()==set.size());
    }
}
//Input: arr = [1,2,2,1,1,3]
//Output: true
//Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.
//Input: arr = [1,2]
//Output: false
//Input: arr = [-3,0,1,-3,1,1,1,-3,10,0]
//Output: true
*/


/*
//FINDING 3-DIGITS EVEN NUMBERS
class Solution {
    public int[] findEvenNumbers(int[] arr) {     //arr=digits
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : arr){
            if(map.containsKey(ele)){      //if ele present phale se hi
                int freq = map.get(ele);    //find freq
                map.put(ele,freq+1);      //then put in map wapas se
            }
            else map.put(ele,1);
        }                                   //this all is called fill the hashmap
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 100; i<999;i+=2){
            int x = i;
            int c = x % 10; x /= 10;
            int b = x % 10; x /= 10;
            int a = x;
            if(map.containsKey(a)){   //check a hai then b hai then c hai
                int aFreq = map.get(a);
                map.put(a,aFreq-1);   //if we use the freq then we decreased the freq
                if(aFreq==1) map.remove(a);
                if(map.containsKey(b)){
                    int bFreq = map.get(b);
                    map.put(b,bFreq-1);
                    if(bFreq==1) map.remove(b);

                    if(map.containsKey(c)){
                        ans.add(i);     //   if present then add in ArrayList
                    }
                    map.put(b,bFreq);
                }
                map.put(a,aFreq);
            }
        }
        int[] ans2 = new int[ans.size()];  //copy change arraylist to array
        for(int i=0;i<ans2.length;i++){
            ans2[i] = ans.get(i);
        }
        return ans2;
    }
}
//Input: digits = [2,1,3,0]
//Output: [102,120,130,132,210,230,302,310,312,320]
//Explanation: All the possible integers that follow the requirements are in the output array.
//Notice that there are no odd integers or integers with leading zeros.
//Input: digits = [2,2,8,8,2]
//Output: [222,228,282,288,822,828,882]
//Explanation: The same digit can be used as many times as it appears in digits.
//In this example, the digit 8 is used twice each time in 288, 828, and 882.
//Input: digits = [3,7,5]
//Output: []
//Explanation: No even integers can be formed using the given digits.
*/


/*
//Longest Substring Without Repeating Characters  --3
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        if(n<=1)return n;
        int maxLen = 0;
        int i = 0, j=0;
        HashMap<Character,Integer> map = new HashMap<>();
        while(j<n){
            char ch = s.charAt(j);
            if(map.containsKey(ch) && map.get(ch)>=i){
                int len = j-i;
                maxLen = Math.max(maxLen,len);
                // i ko leke jao ch ki purani position se aage
                while(s.charAt(i)!=ch) i++;
                i++;      //ek aage nikalna hai
            }
            map.put(ch,j);
            j++;
        }
        int len = j-i;
        maxLen = Math.max(maxLen,len);
        return maxLen;
    }
}
*/



/*
//Check the array pairs divisible by K.        //1497
public boolean canArrange(int arr[], int k){
    HashMap<Integer,Integer> map = new HashMap<>();
    for(int i=0; i<arr.length;i++) {
        int ele = arr[i] % k;
        //int ele = ((arr[i] % k )+k)%k;    //%k use for largert element to smaller  //this line use in place of both above two line
        if(ele<0) ele += k;     //if ele if negative then add plus k
        if (map.containsKey(ele)) {     //if this element aldready exist in map
            int freq = map.get();       //by this line we find the freq
            map.put(ele, freq + 1);         //then by this we update the frequency

        } else map.put(ele, 1);             // first freq given
    }
    if(map.containsKey(0)){          //if map contain 0 and freq not even then false
        if(map.get(0)%2!=0) return false;
        map.remove(0);
    }
    if(k%2==0 && map.containsKey(k/2)){          //if map contain 0 and freq not even then false
        if(map.get(k/2)%2!=0) return false;
        map.remove(k/2);
    }
    for(int key: map.keySet()){           //now traversing in the map
        int rem = k-key;         //k-4     //e.g 5-4=1-----> check this 1 one exist or not in map
        if(!map.containsKey(rem)) return false;     //if value not exist in map
        int keyFreq = map.get(key);         //element ki freq
        int remFreq = map.get(rem);       //a%k + b%k==0
        if(keyFreq!=remFreq) return false;      //if frequency not equal
    }
    return true;
}
*/


/*
//Top View Of The Binary Tree
class Node{
        Node left;
        Node right;
        int data;

        Node(int data){
            this.data = data;
            left = null;
            right = null;
        }
}
public class HashMaps{
    public static void main(String[] args) {

    }
    public static class Pair{
        Node node;
        int level;
        Pair(Node node, int level){
            this.node = node;
            this.level = level;
        }
    }    //TC = O(N) SC = O(n)
    public static void topView(Node root){
        HashMap<Integer,Integer> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        int minLevel = Integer.MAX_VALUE, maxLevel = Integer.MIN_VALUE;
        while(q.size()>0){
            Pair temp = q.remove();
            Node n = temp.node;
            int lvl = temp.level;
            minLevel = Math.min(minLevel, lvl);
            maxLevel = Math.max(maxLevel,lvl);
            if(!map.containsKey(lvl))
                map.put(lvl,n.data);
            if(n.left!=null) q.add(new Pair(n.left, lvl - 1));
            if(n.right!=null) q.add(new Pair(n.right,lvl+1));
        }
        for(int i=minLevel;i<=maxLevel;i++){
            System.out.println(map.get(i)+" ");
        }
    }
}

//INPUT 6
//1 2 6 3 6 4

//OUTPUT: 1 2 5 6
//EXPECTED OUTPUT
//1 2 5 6
*/

//Bottom View Of BINARY TREE---bottom node print


/*
//Burzt Force Time Complxity = o(N2)  SC = O(N)
//Expected Time Limit
class Solution {
    public int countNicePairs(int[] nums) {
        int count = 0;
        int n = nums.length;
        for(int i=0; i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+rev(nums[j])==nums[j]+rev(nums[i])) count++;
            }
        }
        return count;

    }
    public int rev(int n){
        int r = 0;
        while(n!=0){
            r = r*10 + n%10;
            n /= 10;
        }
        return r;
    }
}
*/


/*
//Method 2
class Solution {
    public int countNicePairs(int[] nums) {
        int count = 0;
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n;i++){
            int ele = nums[i] - rev(nums[i]);
            if(map.containsKey(ele)){
                int freq = map.get(ele);
                count += freq;
                count %= 1000000007;  //this do when count increase
                map.put(ele,freq + 1);
            }
            else map.put(ele,1);
        }
        return count;

    }
    public int rev(int n){
        int r = 0;
        while(n!=0){
            r = r*10 + n%10;
            n /= 10;
        }
        return r;
    }
}
//Input: nums = [42,11,1,97]
//Output: 2
//Explanation: The two pairs are:
// - (0,3) : 42 + rev(97) = 42 + 79 = 121, 97 + rev(42) = 97 + 24 = 121.
// - (1,2) : 11 + rev(1) = 11 + 1 = 12, 1 + rev(11) = 1 + 11 = 12.
//Example 2:
//
//Input: nums = [13,10,35,24,76]
//Output: 4
*/


/*
//Copy List with Random Pointer
class Solution {
    public Node copyRandomList(Node head) { //duplicate list    //normal deep copy
        if(head==null) return null;
        Node head2 = new Node(head.val);
        Node temp2 = head2;
        Node temp = head.next;
        while(temp!=null){
            Node dup = new Node(temp.val);
            temp2.next = dup;
            temp2 = dup;
            temp = temp.next;

        }
        HashMap<Node,Node> map = new HashMap<>();   //map me marking ki
        temp2 = head2;
        temp = head;
        while(temp!=null){
            map.put(temp,temp2);
            temp = temp.next;
            temp2 = temp2.next;
        }
        for(Node original : map.keySet()){
            Node duplicate = map.get(original);
            if(original.random!=null)
                duplicate.random = map.get(original.random);
        }
        return head2;
    }
}

//Input: head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
//Output: [[7,null],[13,0],[11,4],[10,2],[1,0]]
//Input: head = [[1,1],[2,1]]
//Output: [[1,1],[2,1]]
//Input: head = [[3,null],[3,0],[3,null]]
//Output: [[3,null],[3,0],[3,null]]
*/




/*
//Unique Length - 3 Palidromic Subsequences
class Solution {
    public int countPalindromicSubsequence(String s) {
        Map<Character,Integer> firstMap = new HashMap<>();
        Map<Character,Integer> lastMap = new HashMap<>();
        for(int i = 0; i<s.length();i++){
            char ch = s.charAt(i);
            if(!firstMap.containsKey(ch)) firstMap.put(ch,i);
            lastMap.put(ch,i);

        }
        int count = 0;
        for(char ch : firstMap.keySet()){
            int firstIdx = firstMap.get(ch);
            int lastIdx = lastMap.get(ch);
            Set<Character> set = new HashSet<>();
            for(int i=firstIdx+1;i<=lastIdx-1;i++){
                set.add(s.charAt(i));
            }
            count += set.size();
        }
        return count;
    }
}
//Input: s = "aabca"
//Output: 3
//Explanation: The 3 palindromic subsequences of length 3 are:
//- "aba" (subsequence of "aabca")
//- "aaa" (subsequence of "aabca")
//- "aca" (subsequence of "aabca")
//Input: s = "adc"
//Output: 0
//Explanation: There are no palindromic subsequences of length 3 in "adc".
//Input: s = "bbcbaba"
//Output: 4
//Explanation: The 4 palindromic subsequences of length 3 are:
//- "bbb" (subsequence of "bbcbaba")
//- "bcb" (subsequence of "bbcbaba")
//- "bab" (subsequence of "bbcbaba")
//- "aba" (subsequence of "bbcbaba")
*/





