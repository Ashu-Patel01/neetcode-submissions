class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int prevCost1 = cost[0];
        int prevCost2 = cost[1];
       for(int i = 2; i<cost.length; i++){
        int totalCost = Math.min(prevCost1, prevCost2) + cost[i];
        prevCost1 = prevCost2;
        prevCost2 = totalCost;
       }
       return Math.min(prevCost1, prevCost2);
    }
}
