class Solution {
    public String reverseVowels(String s) {

        char[] chArray = s.toCharArray();
        int left = 0;
        int right = chArray.length -1;
        

        while(left < right)
        {
            for(int leftIndex = left; leftIndex < right; leftIndex++)
            {
                char ch1 = chArray[left];
                if(ch1=='a' || ch1=='e' || ch1=='i' || ch1=='o' || ch1=='u'||
                ch1=='A' || ch1=='E' || ch1=='I' || ch1=='O' || ch1=='U')
                {
                    left = leftIndex ;
                    break;
                }
                else{
                    left++;
                }
            }
                
            for(int rightIndex = right; rightIndex > left; rightIndex--)
            {
                char ch2 = chArray[right];
                if(ch2=='a' || ch2=='e' || ch2=='i' || ch2=='o' || ch2=='u'||
                ch2=='A' || ch2=='E' || ch2=='I' || ch2=='O' || ch2=='U')
                {
                    right = rightIndex ;
                    break;
                }
                else{
                    right--;
                }
            }

            char temp = chArray[left];
            chArray[left] = chArray[right];
            chArray[right] = temp;

            left++;
            right--;
        }
        String reversedVowel = String.valueOf(chArray);
        return reversedVowel;
    }
}