class Solution {
    public int climbStairs(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        int result = climbStairsMain(n, memo);

        return result;
        
    }

    public static int climbStairsMain(int n, int[] memo)
    {
        if(n <= 1)
        {
            return 1;
        }

        if(memo[n] != -1)
        {
            return memo[n];
        }

        int previous = climbStairsMain(n - 1, memo);
        int beforePrevious = climbStairsMain(n - 2, memo);
        int result = previous + beforePrevious;

        memo[n] = result;

        return result;
    }
}