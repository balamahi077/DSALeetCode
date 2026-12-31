class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        // HashMap<Integer,Integer> seen = new HashMap<>();

        // for(int i = 0; i < nums.length; i++)
        // {
        //     if(seen.containsKey(nums[i])) 
        //     {
        //         if(i - seen.get(nums[i]) <= k)
        //             return true;
        //     }
        //     seen.put(nums[i],i);
        // }
        // return false;


        int n=nums.length;
        if(k==0) return false;

        HashSet<Integer> st = new HashSet<>();
        for(int i = 0; i < Math.min(n,k);i++){
            if(st.contains(nums[i])) return true;
            st.add(nums[i]);
        }
        int i=0;
        int j=k;
        while(j < n){
            if(st.contains(nums[j])) return true;
            st.remove(nums[i]);
            st.add(nums[j]);
            i++;
            j++;

        } 
         return false;
    }
}