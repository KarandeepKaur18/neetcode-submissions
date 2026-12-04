// We can have two approaches in our thinking one is Hashset and other is two pointer but using hashset is going to 
// take up extra space so optimal solution is using two pointer approach for this . 
//  003356
class solution{
    public int removeDuplicates(int[] nums){
        int i = 0;

        for(int j = 1;i<nums.length;i++){
            if(nums[i] != nums[j]){
                i++;
                nums[i] = nums[j];
            }
        }

        return i+1;
    }
}