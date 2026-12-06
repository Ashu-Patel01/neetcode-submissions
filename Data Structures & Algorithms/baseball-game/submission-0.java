class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> record = new ArrayList<>();
        for(int i=0; i<operations.length; i++){
            String op = operations[i];
            if(op.equals("+")){
                int n = record.size();
                record.add(record.get(n-1)+record.get(n-2));
            }
            else if(op.equals("D")){
                int n = record.size();
                record.add(record.get(n-1)*2);
            }
            else if(op.equals("C")){
                record.remove(record.size()-1);
            }else{
                record.add(Integer.parseInt(op));
            }
        }
        int sum = 0;
        for(int n:record){
            sum+=n;
        }
        return sum;
    }
}