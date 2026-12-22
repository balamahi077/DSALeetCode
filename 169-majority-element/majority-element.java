class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer,Integer> hmm = new HashMap<>();

        for(int num : nums)
        {
            hmm.put(num,hmm.getOrDefault(num,0) +1);
        }

        for(Map.Entry<Integer,Integer> entry : hmm.entrySet())
        {
            if(entry.getValue() > nums.length / 2)
                return entry.getKey();
        }
        return -1;
    }
}