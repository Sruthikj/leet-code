class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        HashMap<Integer,Integer> h1 = new HashMap();
        
        for(int i=0;i<nums.length;i++)
        {
            if(h1.containsKey(target-nums[i]))
            {
                res[0] = h1.get(target-nums[i]);
                res[1] = i;
                break;
            }
            else
            {
                h1.put(nums[i],i);
            }
        }
        return res;
    }
}