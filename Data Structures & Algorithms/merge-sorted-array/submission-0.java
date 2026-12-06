class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j=0;
        for(int i=nums1.length-1; i>nums1.length-1-(nums2.length); i--){
            if(j<nums2.length){
                nums1[i] = nums2[j];
                j++;
            }
        }
        java.util.Arrays.sort(nums1);
    }
}