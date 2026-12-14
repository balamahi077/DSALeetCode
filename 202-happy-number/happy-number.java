class Solution {
    public boolean isHappy(int n) {

        Set<Integer> visited = new HashSet<>();

        while(n != 1)
        {

            if(visited.contains(n))
            {
                return false;
            }

            visited.add(n);
            int newValue = 0;

            while(n > 0)
            {
                int num = n % 10;

                newValue += num * num;

                n = n / 10;
            }

            n = newValue;
        }
        return true;
    }
}