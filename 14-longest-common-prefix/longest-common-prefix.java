class Solution {
    public String longestCommonPrefix(String[] strs) {

        StringBuilder sb = new StringBuilder();
        Arrays.sort(strs);

        String wordOne = strs[0];
        String wordTwo = strs[strs.length-1];
        int index = 0;

        while(index < wordOne.length())
        {
            if(wordOne.charAt(index) == wordTwo.charAt(index))
            {
                sb.append(wordOne.charAt(index));
                index++;
            }
            else
                break;
        }
        return sb.toString();
        
    }
}