public class LCSAlgorithm {

    // calculates the Longest Common Subsequence

    public static int findLCS(String str1, String str2) {

        int m = str1.length();
        int n = str2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(
                        dp[i - 1][j],
                        dp[i][j - 1]
                    );
                }
            }
        }

        return dp[m][n];
    }

    // calculates similarity percentage
    
    public static double similarity(String str1, String str2) {

        int lcs = findLCS(str1, str2);

        if (str1.isEmpty() && str2.isEmpty()) {
            return 100.0;
        }

        return (2.0 * lcs) / (str1.length() + str2.length()) * 100;
    }
}
