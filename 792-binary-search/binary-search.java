class Solution {
    public int search(int[] nums, int target) {

        int getIndex = getTargetIndex(0,nums.length-1,target,nums);
        return getIndex;
        
    }

    public static int getTargetIndex(int left, int right, int k, int[] arr)
    {
        if(left > right)
            return -1;
            
        int midIndex = left + (right - left) / 2;

        if(arr[midIndex] == k)
            return midIndex;

        if(arr[midIndex] < k)
            return getTargetIndex(midIndex+1,right,k,arr);
        else
            return getTargetIndex(left,midIndex-1,k,arr);
    }
}