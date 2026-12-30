class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ar1[]=new int[n];
        int ar2[]=new int[n];
        int arr[]=new int[n];
        int p=1;
        for(int i=0;i<n;i++)
        {
            ar1[i]=p;
            p=p*nums[i];
        }
        p=1;
        for(int i=n-1;i>-1;i--)
        {
            ar2[i]=p;
            p=p*nums[i];
        }
        for(int i=0;i<n;i++)
        arr[i]=ar1[i]*ar2[i];
        return arr;
    }
}  
