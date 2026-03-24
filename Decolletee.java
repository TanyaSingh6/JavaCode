/*
public class Decolletee {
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

        return max_Profit;
    }
}
//5
*/

/*
//Remove Duplicates From Sorted Array
public class Decolletee {
    public static void main(String[] args){
        int nums[] = {1,1,2};
        System.out.println(removeDuplicates(nums));
    }
    public static int removeDuplicates(int[] nums){
        int count =0;
        for(int i=0; i<nums.length;i++){
            if(i<nums.length-1 && nums[i]==nums[i+1])
            {
                continue;
            }
            else{
                nums[count]=nums[i];
                count++;
            }
        }
        return count;
    }
}
//2
*/

/*
import java.util.Scanner;
public class Decolletee {
    public static String getCompressedString(String str){
        String ans = "";
        int count = 0;
        char ch = str.charAt(0);
        for(int i = 0; i<str.length(); i++){
            if(str.charAt(i) == ch){
                count++;
            } else{
                ans += ch;
                if(count>1) {
                    ans += count;
                    count = 1;
                }
                ch = str.charAt(i);

            }
            if(i == str.length()-1){
                ans += str.charAt(i);
                if(count>1){
                    ans += count;
                    count = 1;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(getCompressedString(str));
    }
}
//aaadfvfgbghhh
//a3dfvfgbgh3
*/

//public class Decolletee {
//    public static void main(String[] args){
//        String s="A man, a plan, a canal: Panama";
//        System.out.println(isPalindrome(s));
//}
//    public static boolean isPalindrome(String s) {
//        s = s.toLowerCase().replaceAll("[^A-Za-z0-9]", "");
//        int i = 0;
//        int j = s.length()-1;
//        while(i<=j) {
//            if (s.charAt(i) != s.charAt(j)) {
//                return false;
//            }
//            i++;
//            j--;
//        }
//        return true;
//    }
//}
////true


/*
import java.util.HashMap;
public class Decolletee {
    public static void main(String[] args) {
        String s = "MCMXIV"; // Roman numeral for 1914
        System.out.println(RomanToInteger(s));
    }

    public static int RomanToInteger(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.put('I', 1);
        hm.put('V', 5);
        hm.put('X', 10);
        hm.put('L', 50);
        hm.put('C', 100);
        hm.put('D', 500);
        hm.put('M', 1000);

        int result = hm.get(s.charAt(s.length() - 1)); // start with last char value
        for (int i = s.length() - 2; i >= 0; i--) {
            if (hm.get(s.charAt(i)) < hm.get(s.charAt(i + 1))) {
                result -= hm.get(s.charAt(i)); // subtract if smaller before bigger
            } else {
                result += hm.get(s.charAt(i)); // otherwise add
            }
        }
        return result;
    }
}
//1914




public class Decolletee {
    public static void main(String[] args) {
        String num1 = "456";
        String num2="77";
        System.out.println(addStrings(num1,num2));
    }
    public static String addStrings(String num1, String num2){
        int i = num1.length()-1;
        int j = num2.length()-1;
        int carry = 0;
        StringBuilder sb = new StringBuilder();
        while(i>=0 || j>=0 || carry!=0){
            int digit1 = i>=0 ? num1.charAt(i) - '0' : 0;
            int digit2 = j>=0 ? num2.charAt(j)-'0' : 0;
            int sum=digit1+digit2+carry;
            carry= sum/10;
            sb.append(sum%10);
            i--;
            j--;

        }
        return sb.reverse().toString();
    }
}
//533
*/










