class Solution {
    public boolean searchMatrix(int[][] matrix, int target) 
    {
        int m=matrix.length,n1=matrix[0].length,k=0;
        int nums[]=new int[m*n1];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n1;j++)
            {
                nums[k++]=matrix[i][j];
            }
        }
        Arrays.sort(nums);
        int low=0,n=nums.length,high=n-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(nums[mid]==target)
            return true;
            else if(nums[mid]>target)
            high=mid-1;
            else
            low=mid+1;
        }
        return false;
    }
}
