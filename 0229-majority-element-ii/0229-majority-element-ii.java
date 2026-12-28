class Solution {
    public List<Integer> majorityElement(int[] nums) 
    {
        List<Integer> res = new ArrayList<Integer>();
        int n = nums.length/3;

        int ele1 = Integer.MIN_VALUE;
        int count1 = 0;

        int ele2 = Integer.MIN_VALUE;
        int count2 = 0;

        for(int i=0;i<nums.length;i++)
        {
            if(count1==0 && ele2!=nums[i])
            {
                ele1 = nums[i];
                count1++;
            }
            else if(count2==0 && ele1!=nums[i])
            {
                ele2 = nums[i];
                count2++;
            }
            else if(ele1 == nums[i])
            {
                count1++;
            }
            else if(ele2 == nums[i])
            {
                count2++;
            }
            else
            {
                count1--;
                count2--;
            }
        }

        int c1 = 0;
        int c2 = 0;

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==ele1)
            {
                c1++;
            }
            else if(nums[i]==ele2)
            {
                c2++;
            }
        }

        if(c1>n) {res.add(ele1);}
        if(c2>n) {res.add(ele2);}
        
        return res;
    }
}