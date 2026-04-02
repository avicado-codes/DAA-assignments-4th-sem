

public class LCS {
    public static void main(String[] args) {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";

        int lengthRec = lcs_r(s1, s2);
        System.out.println("Recursive LCS length: " + lengthRec);

        String subseq = lcs_dp(s1, s2);
        System.out.println("LCS subsequence: " + subseq);

    }

    static int lcs_recursive(String s1, String s2, int m, int n, int[][] memo){
        if(m == 0 || n == 0)    return 0;

        if(memo[m][n] != -1)    return memo[m][n];

        if(s1.charAt(m-1) == s2.charAt(n-1))
            return memo[m][n] = 1 + lcs_recursive(s1, s2, m-1, n-1, memo);

        return memo[m][n] = Math.max(lcs_recursive(s1, s2, m-1, n, memo),lcs_recursive(s1, s2, m, n-1, memo));
    }

    static int lcs_r(String s1, String s2){
        int m = s1.length();
        int n = s2.length();

        int[][] memo = new int[m+1][n+1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                memo[i][j] = -1;
            }
        }

        return lcs_recursive(s1, s2, m, n, memo);
    }

    static String lcs_dp(String s1, String s2){
        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m+1][n+1];
        String[][] subsequence = new String[m+1][n+1];

        // the logic below is to find out the length of lcs

        // for (int i = 1; i <= m; i++) {
        //     for (int j = 1; j <= n; j++) {
        //         if (s1.charAt(i-1) == s2.charAt(j-1)) {
        //             dp[i][j] = 1 + dp[i-1][j-1];
        //         }
        //         else{
        //             dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
        //         }
        //     }
        // }

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                subsequence[i][j] = "";
            }
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                    subsequence[i][j] = subsequence[i-1][j-1] + s1.charAt(i-1);
                }
                else if (dp[i-1][j] >= dp[i][j-1]) {
                    dp[i][j] = dp[i-1][j];
                    subsequence[i][j] = subsequence[i-1][j];
                }
                else{
                    dp[i][j] = dp[i][j-1];
                    subsequence[i][j] = subsequence[i][j-1];
                }
            }
        }

        return subsequence[m][n];
    }
}
