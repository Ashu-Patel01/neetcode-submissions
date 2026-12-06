class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int a=0;
        int count=0;
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i]==nums[j]){
                    a = j-i;
                    count++;
                }
            }
        }
        if(count==0){
            return false;
        }
        if(a<=k){
            return true;
        }
        else{
            return false;
        }
    }
}