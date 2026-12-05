class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int i = 0;
        int j = 0;
        ArrayList<Integer> res = new ArrayList<>();
        
        while(i<nums1.length && j<nums2.length){
            if(nums1[i] == nums2[j]){
                res.add(nums1[i]);
                i++;
                j++;
            }else if(nums1[i] < nums2[j]){
                i++;
            }else{
                j++;
            }
        }

        int[] ans = new int[res.size()];
        for(int k = 0;k<res.size();k++){
            ans[k] = res.get(k);
        }

        return ans;
    }
}
// time : O(n+m);
// space : O(min(m,n))