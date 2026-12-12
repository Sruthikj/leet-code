class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length==0)
        {
            return 0;
        }
        HashSet<Integer> h1 = new HashSet<>();

        for(Integer i: nums)
        {
            h1.add(i);
        }

        int longest = 1;

        for(Integer x: h1)
        {
            if(!(h1.contains(x-1)))
            {
                int start = x;
                int count = 0;
                while(h1.contains(start))
                {
                    count++;
                    start++;
                }
                if(count>longest)
                {
                    longest = count;
                }
            }
        }
        return longest;
    }
}