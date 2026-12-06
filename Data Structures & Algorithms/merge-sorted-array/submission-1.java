class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j=0;
        for(int i=nums1.length-1; i>nums1.length-1-(nums2.length); i--){
            if(j<nums2.length){
                nums1[i] = nums2[j];
                j++;
            }
        }
        for(int i=0; i<nums1.length; i++){
            int temp =0;
            for(int k=0; k<nums1.length; k++){
                if(nums1[k]>nums1[i]){
                    temp = nums1[i];
                    nums1[i]=nums1[k];
                    nums1[k] = temp;
                }
            }
        }
    }
}
