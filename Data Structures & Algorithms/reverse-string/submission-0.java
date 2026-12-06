class Solution {
    public void reverseString(char[] s) {
        String reverse = "";
        for(int i=s.length-1;  i>=0; i--){
            reverse += s[i];
        }
        char result[] = reverse.toCharArray();
        for(int i=0; i<result.length; i++){
            s[i] = result[i];
        }
    }
}