class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int right=nums1.length-1;
        for(int i=0;i<n;i++)
        {
            nums1[right]=nums2[i];
            right--;
        }
        Arrays.sort(nums1);
        
    }
}