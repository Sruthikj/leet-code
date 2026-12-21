class Solution {
    public int maximumDifference(int[] nums) 
    {
        int min = nums[0];
        int diff = -1;

        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]<min)
            {
                min = nums[i];
            }
            if(nums[i] - min > diff && nums[i] - min != 0)
            {
                diff = nums[i] - min;
            }
        }

        return diff;
    }
}