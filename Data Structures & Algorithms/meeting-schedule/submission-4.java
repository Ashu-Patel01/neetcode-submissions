/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        int count = 0;
        int temp = 0;
        for(int i=0; i<intervals.size(); i++){
            for(int j=i+1; j<intervals.size(); j++){
                int s1 = intervals.get(i).start;
                int e1 = intervals.get(i).end;
                int s2 = intervals.get(j).start;
                int e2 = intervals.get(j).end;
                if((e1<=s2 && e1<e2) || (e2<s1 && e2<=e1)){
                    temp++;
                }else{
                    count++;
                }
            }
        }
        if(count==0){
            return true;
        }
        else{
            return false;
        }
    }
}
