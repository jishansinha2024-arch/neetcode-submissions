class Solution {
    public int maxSubArray(int[] nums) {
        int max=nums[0],right=1,sum=nums[0];
        while(right<nums.length)
        {
            if(sum<0)
            {
                sum=0;
            }
            sum=sum+nums[right];
            max=(max>sum)?max:sum;
            right++;
        }
        return max;
    }
}
