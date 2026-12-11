class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer,Integer> h1  = new HashMap<>();
        int max = 0;
        int ele = 0;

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

        for(Integer key:h1.keySet())
        {
            if(h1.get(key)>max)
            {
                max = h1.get(key);
                ele = key;
            }
        }

        return ele;
    }
}