public class ks_dp {
    public static void main(String[] args){
        int[] val = {1, 2, 5, 6};
        int[] wt = {2, 3, 4, 5};
        int W = 8;

        System.out.println(knapsackDP(val, wt, W));
        System.out.println(knapsackR(val, wt, W));
    }

    public static int knapsackDP(int[] val, int[] wt, int W){
        int n = val.length;
        int[][] dp = new int[n+1][W+1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if(i == 0 || w == 0)    dp[i][w] = 0;

                else if(wt[i-1] <= w)  dp[i][w] = Math.max(dp[i-1][w],(val[i-1]+dp[i-1][w-wt[i-1]]));

                else    dp[i][w] = dp[i-1][w];
            }
        }

        return dp[n][W];

    }

    static int knapsackR(int[] val, int[] wt, int W) {
        int n = val.length;

        // Memoization table to store the results
        int[][] memo = new int[n + 1][W + 1];

        // Initialize memoization table with -1
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= W; j++)
                memo[i][j] = -1;
        }

        return knapsackRec(W, val, wt, n, memo);
    }

    static int knapsackRec(int W, int[] val, int[] wt, int n, int[][] memo){

        // base case
        if(n == 0 || W == 0)    return 0;

        if(memo[n][W] != -1)    return memo[n][W];  

        int pick = 0;
        if(wt[n-1] <= W){
            pick = val[n-1]+knapsackRec(W - wt[n-1], val, wt, n - 1, memo);
        }

        int notPick = knapsackRec(W, val, wt, n-1, memo);

        return memo[n][W] = Math.max(pick,notPick);

    }

}
