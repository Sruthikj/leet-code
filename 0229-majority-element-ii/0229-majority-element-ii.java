class Solution {
    public List<Integer> majorityElement(int[] nums) 
    {
        List<Integer> res = new ArrayList<>();
        int n = nums.length/3;
        for(int i=0;i<nums.length;i++)
        {
            boolean isPresent = false;
            for(int k=0;k<i;k++)
            {
                if(nums[i]==nums[k])
                {
                    isPresent = true;
                    break;
                }
            }
            if(isPresent)
            {
                continue;
            }
            int count = 1;
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {
                    count++;
                }
            }
            if(count>n)
            {
                res.add(nums[i]);
            }
        }
        return res;
        
    }
}