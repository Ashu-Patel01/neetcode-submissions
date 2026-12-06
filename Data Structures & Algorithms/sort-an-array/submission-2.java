class Solution {
    public int[] sortArray(int[] nums) {
        for(int i=0; i<nums.length; i++){
            int temp =0;
            for(int j=0; j<nums.length; j++){
                if(nums[j]>nums[i]){
                    temp = nums[i];
                    nums[i]=nums[j];
                    nums[j] = temp;
                }
            }
        }
    return nums;
    }
}