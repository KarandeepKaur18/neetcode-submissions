// Without creating a new array this will help to preserver the space complexity to the O(1);

class Solution {
    public void rotateArray(int[] nums) {

        int temp = nums[0];

        for (int i = 1; i < nums.length; i++) {
            nums[i - 1] = nums[i];
        }

        nums[nums.length - 1] = temp;
    }
}
// time :O(1)
// Space = O(1);

// --------------------------------------------------Left ROtate by K elements ------------------------
class Solution {
    public void rotateArray(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
        reverse(nums, 0, n - 1);
    }

    public void reverse(int[] nums, int start, int end) {

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}

// Time = O(n);
// Space = O(1);

