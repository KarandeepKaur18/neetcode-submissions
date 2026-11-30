class Solution {
    public void heapify(int[] nums, int ind, int val) {
        nums[ind]=val;
        while(ind>0){
            int parent=(ind-1)/2;
            if(nums[parent]>nums[ind]){
                int temp=nums[parent];
                nums[parent]=nums[ind];
                nums[ind]=temp;
                ind =parent;
            }
            else{
                break;
            }
        }
        

    }
}