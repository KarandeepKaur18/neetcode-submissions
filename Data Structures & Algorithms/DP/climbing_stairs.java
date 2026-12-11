// MEMOIZATION SOLUTION : 

class Solution {


    public int helper(int n, int[] arr){

        if(n==1 || n==2){
            return n;
        }


        if(arr[n] != -1){
            return arr[n];
        }


        return ar[n] = climbStairs(n-1,arr) + climbStairs(n-2,arr);
    }


    public int climbStairs(int n) {

        ArrayList<int> ar = new ArrayList<>();
        for(int i = 0;i<ar.size();i++){
            ar[i] = -1;
        }
        
        int ans = helper(n,ar);
        return ans;
        
    }
}


// TABULATION SOLUTION 

