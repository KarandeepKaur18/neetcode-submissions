// Best approach for this is the two pointer approach 
// Time :O(n) Space : O(1);
// Logic : Move te non zero numbers to the front and the zeroes will automatically shift to the last . 
class Solution {
    public void moveZeroes(int[] nums) {
        int j = 0;

        for(int i = 0;i<nums.length;i++){
            if(nums[i] != 0 ){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] =  temp;

                j++;
            }
        }
    }
}
