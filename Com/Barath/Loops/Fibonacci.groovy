package Com.Barath.Loops

int[] dp = new int[10]
dp[1] = 1
for (int i = 2; i < 10; i++) {
    dp[i] = dp[i - 1] + dp[i - 2]
}
for (int i : dp) {
    print(i + " ")
}
