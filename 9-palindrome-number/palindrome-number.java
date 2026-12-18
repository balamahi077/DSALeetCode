class Solution {
    public boolean isPalindrome(int x) {

        int count = countNumber(x);
        int n = count / 2;
        int reversedRightHalf = 0;

        while(n > 0){
            int digit = x % 10;
            reversedRightHalf = reversedRightHalf * 10 + digit;
            x = x / 10;
            n--;
        }

        if(count % 2 == 0){
            if(x == reversedRightHalf)
                return true;
        }
        else{
            x = x / 10;
            if(x == reversedRightHalf)
                return true;
        }
        return false;
    }

    public static int countNumber(int num)
    {
        int count = 0;
        while(num > 0){
            num = num / 10;
            count++;
        }
        return count;
    }
}