class Solution {
    public int singleNumber(int[] nums) {
        
        HashMap<Integer,Integer> h1 = new HashMap<>();

        for(int i=0;i<nums.length;i++)
        {
            if(h1.containsKey(nums[i]))
            {
                h1.put(nums[i],h1.get(nums[i])+1);
            }
            else
            {
                h1.put(nums[i],1);
            }
        }
        for(Integer x:h1.keySet())
        {
            if(h1.get(x)==1)
            {
                return x;
            }
        }
        return -1;
    }
}