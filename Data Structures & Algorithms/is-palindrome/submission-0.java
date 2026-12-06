class Solution {
    public boolean isPalindrome(String s) {
        String reverse = "";
        s = s.replaceAll("[^a-zA-Z0-9 ]", "");
        String str = s.replace(" ", "");
        System.out.println(str);
        for(int i=str.length()-1; i>=0; i--){
            reverse += str.charAt(i);
        }
        if(reverse.equalsIgnoreCase(str)){
            return true;
        }
        else{
            return false;
        }
    }
}
