class Solution {
    public int numDecodings(String s) {

        int n = s.length();

        int[] dp = new int[n + 1];

        // Base case
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            // Choice 1: Take one digit
            if (s.charAt(i - 1) != '0') {
                dp[i] += dp[i - 1];
            }

            // Choice 2: Take two digits
            if (i >= 2) {

                int two = Integer.parseInt(s.substring(i - 2, i));

                if (two >= 10 && two <= 26) {
                    dp[i] += dp[i - 2];
                }
            }
        }

        return dp[n];
    }
}