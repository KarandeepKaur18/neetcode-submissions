import java.util.*;

class Solution {
    public int[] unionArray(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            set.add(nums2[i]);
        }

        int[] ans = new int[set.size()];

        int i = 0;

        for (int num : set) {
            ans[i++] = num;
        }

        Arrays.sort(ans);

        return ans;
    }
}