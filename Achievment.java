package LeetCode;

/*
//Remove Element
class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        int count=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=val){
                nums[count]=nums[i];     //nums[count] add non equal t val values
                count++;
            }
        }
        return count;

    }
}
//Input: nums = [3,2,2,3], val = 3
//Output: 2, nums = [2,2,_,_]
*/



/*
//Remove Duplicates from Sorted Array
class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length==0) return 0;
        int count =1 ;
        for(int i =1 ; i<nums.length;i++){
            if(nums[i]!=nums[count-1]){
                nums[count]=nums[i];
                count++;

            }
        }
        return count;
    }
}
*/
//Input: nums = [0,0,1,1,1,2,2,3,3,4]
//Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]


//BestTimeTOBUYAndSellStock
public class Achievment{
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

