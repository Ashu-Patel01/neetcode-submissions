class Solution {
    public int[] sortArray(int[] nums) {
        for(int i=0; i<nums.length; i++){
            int temp =0;
            for(int j=0; j<nums.length; j++){
                if(nums[i]>nums[j]){
                    temp = nums[j];
                    nums[j]=nums[i];
                    nums[i] = temp;
                }
            }
        }
    for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
        int temp1 = nums[i];
        nums[i] = nums[j];
        nums[j] = temp1;
}
return nums;
    }
}