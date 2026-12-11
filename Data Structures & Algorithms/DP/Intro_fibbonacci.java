class Intro_fibbonacci{
    public static int fibbonaci(int n){
        if(n<=1){
            return n;
        }

        return fibbonaci(n-1) + fibbonaci(n-2);

    }

    // MEMORIZATION

    public static int dp_fibb(int n,Arraylist<int> ar){
        if(n<=1){
            return n;
        }

        if(ar[n] != 1){
            return ar[n];
        }

        return ar[n] = dp_fibb(n-1,ar) + dp_fibb(n-2,ar);
    }

    // TABULARIZATION:

    public static int dp_ta_fibb(int n){
        ArrayList<Integer> dp_tab = new ArrayList<>();
        dp_tab[0] = 0;
        dp_tab[1] = 1;

        for(int i = 2;i<=n;i++){
            dp[i] = do[i-1] + dp[i-2];
        }

        return dp[n];
    }
}

public class main{
    public static void main(String[] args){
        nt n = 6;

        ArrayList<Integer> ar = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            ar.add(-1);
        }
        int ans = dp_fibb(n,ar);
        System.out.println(ans);
    }
}