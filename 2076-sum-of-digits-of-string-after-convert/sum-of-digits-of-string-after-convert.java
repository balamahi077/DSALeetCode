class Solution {
    public int getLucky(String s, int k) {
        int sum = 0;
        for(int i = 0; i < s.length(); i++)
        {
            int position = s.charAt(i) - 'a' +1;
            sum += (position / 10) + (position % 10);
        }
        while (k > 1) {
            int nextSum = 0;
            while (sum > 0) {
                nextSum += sum % 10;
                sum /= 10;
            }
            sum = nextSum;
            k--;
        }

        return sum;
    }
}