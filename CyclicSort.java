package Sorting;

/*
//MISSING NUMBER    ---WAY 1
    class Solution {
        public int missingNumber(int[] nums) {
            int n = nums.length;
            boolean[] b = new boolean[n+1];
            for(int ele : nums){
                b[ele] = true;
            }
            for(int i=0;i<=n;i++){
                if(b[i]==false) return i;

            }
            return 55;


        }
    }
}
//Input: nums = [3,0,1]
//
//Output: 2
//
//Explanation:
//
//n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.
 */


/*
//MISSING NUMBER      WAY 2
class Solution {
    public void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int i=0;
        while(i<n){
            if(nums[i]==i || nums[i]==n) i++;
            else{
                swap(i,nums[i],nums);
            }
        }
        for(i=0;i<n;i++){
            if(nums[i]!=i) return i;
        }
        return i;
    }
}
*/


/*
//Duplicate Number -287
class Solution {
    public void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public int findDuplicate(int[] arr) {
        while(true){
            int ele = arr[0];
            if(arr[ele]==ele) return ele;
            swap(0,ele,arr);
        }
    }
}
*/
//Examples 1:
//Input: nums = [1,3,4,2,2]
//Output: 2
//Example 2:
//
//Input: nums = [3,1,3,4,2]
//Output: 3



/*
//Find All Numbers Disappeared in an Array
class Solution {
    public void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n= nums.length;
        int i=0;
        while(i<n){
            int ele = nums[i];       //ele should be at ele-1 index
            if(nums[i]==i+1 || nums[i]==nums[ele-1]) i++;      //ele=nums[i]
            else{
                swap(i,ele-1,nums);
            }

        }
        List<Integer> ans = new ArrayList<>();
        for(i=0;i<n;i++){
            if(nums[i]!=i+1) ans.add(i+1);
        }
        return ans;
    }
}
//Example 1:
//Input: nums = [4,3,2,7,8,2,3,1]
//Output: [5,6]
//Example 2:
//Input: nums = [1,1]
//Output: [2]
*/



//First Missinf Positive








