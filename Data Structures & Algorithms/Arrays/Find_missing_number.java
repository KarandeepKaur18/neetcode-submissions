class Solution {
    public int missingNumber(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int sum = 0;

        for(int i = 0;i<nums.length;i++){
            if(nums[i] > largest){
                largest = nums[i];
            }
            sum += nums[i];

        }

        int target = ((largest) * (largest+1))/2;
        int ans = target - sum;
        if(ans == 0){
            return largest+1;
        }else{
            return ans;
        }
    }
}

// Time = O(n);
// Space = O(1)


// if interviewer disscuss about integer overflow then discuss xor approach 
class Solution {
    public int missingNumber(int[] nums) {

        int xor = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            xor = xor ^ nums[i];
            xor = xor ^ i;
        }

        xor = xor ^ n;

        return xor;
    }
}