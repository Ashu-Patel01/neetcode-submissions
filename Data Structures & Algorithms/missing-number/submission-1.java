class Solution {
    public int missingNumber(int[] nums) {
        int i=0;
        for(i=0; i<nums.length; i++){
            int count=0;
            for(int j=0; j<nums.length; j++){
                if(i==nums[j]){
                    count++;
                }
            }
            if(count==0){
                break;
            }
        }
        return i;
    }
}
