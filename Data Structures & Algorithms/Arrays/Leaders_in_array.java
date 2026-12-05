// Here we traverse from the left end to the right but it is making it litlle complex so approach 2 is moving from the right 
// towards left and thus this will prevenet unnecessary complexity. 

class Solution {
    public List<Integer> leaders(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        ArrayList<Integer> res = new ArrayList<>();
        

        while(left < nums.length-1){
            if(nums[right] > nums[left]){
                left++;
                right = nums.length-1;
            }else{
                right--;
                if(left == right){
                    res.add(nums[left]);
                    right = nums.length-1;
                    left++;
                }
            }
        }

        res.add(nums[left]);
        return res;
        
    }
}



// -----------------------------2ND APPROACH ------------------------------------------------------

import java.util.*;

class Solution {
    public List<Integer> leaders(int[] nums) {

        ArrayList<Integer> res = new ArrayList<>();

        int maxi = Integer.MIN_VALUE;

        for (int i = nums.length - 1; i >= 0; i--) {

            if (nums[i] >= maxi) {
                res.add(nums[i]);
                maxi = nums[i];
            }
        }

        Collections.reverse(res);

        return res;
    }
}