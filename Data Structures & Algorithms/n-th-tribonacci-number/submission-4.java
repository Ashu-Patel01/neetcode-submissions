class Solution {
    public int tribonacci(int n) {
        int[] t = new int[n+1];
        t[0] = 0;
        if(n==0){
            return 0;
        }
        t[1] = 1;
        if(n==1 || n==2){
            return 1;
        }
        t[2] = 1;
        int i = 3;
        while(i<=n){
            t[i] = t[i-3]+t[i-2]+t[i-1];
            i++;
        }
        return t[n];
    }
}