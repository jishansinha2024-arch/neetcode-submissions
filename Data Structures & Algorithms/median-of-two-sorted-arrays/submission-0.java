class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int merged[]=new int[nums1.length+nums2.length];
        int i=0,j=0,k=0;
        while(i<nums1.length && j<nums2.length)
        {
            if(nums1[i]<=nums2[j])
            {
                merged[k++]=nums1[i++];
            }
            else
            merged[k++]=nums2[j++];
        
        }
        while(i<nums1.length)
        merged[k++]=nums1[i++];
        while(j<nums2.length)
        merged[k++]=nums2[j++];
        if(k%2!=0)
        return merged[(k-1)/2];
        else
        return (double)((merged[k/2-1]+merged[k/2]))/2.00;
    }
}
