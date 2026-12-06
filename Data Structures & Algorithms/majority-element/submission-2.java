class Solution {
    public int majorityElement(int[] nums) {
        int len = nums.length;
        java.util.Arrays.sort(nums);
        return nums[len/2];
    }
}