class Solution {
    public int differenceOfSum(int[] nums) {

        int sumOfNums = 0;
        int sumOfDigits = 0;

        for(int i = 0; i < nums.length; i++)
        {
            int num = nums[i];
            sumOfNums += num;
            while(num > 9)
            {
                sumOfDigits += num % 10;
                num /= 10;
            }
            sumOfDigits += num;
        }
        int diff = sumOfNums - sumOfDigits;
        return diff;
    }
}