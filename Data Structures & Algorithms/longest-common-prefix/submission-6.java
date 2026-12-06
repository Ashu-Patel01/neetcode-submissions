class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 1){
            
            return strs[0];
        }
        char arr1[] = strs[1].toCharArray();
        char arr2[] = strs[0].toCharArray();
        String temp1 = "";
        int l = Math.min(strs[1].length(), strs[0].length());
        for(int i=0; i<l; i++){  //3
        // System.out.println(arr1[i] + " " + arr2[i]);
        // System.out.println(arr2[i]);
            if(arr1[i]==arr2[i]){
                temp1 += arr1[i];
            }
            else{
                break;
            }
        }

        System.out.println(temp1);

        if(temp1.isEmpty()){
            return temp1;
        }
        String result ="";
        char arr4[] = temp1.toCharArray();
        for(int i=2; i<strs.length; i++){
            int l1 = Math.min(arr4.length, strs[i].length());
            char arr3[] = strs[i].toCharArray();
            for(int j=0; j<l1; j++){
                if(arr4[j]==arr3[j]){
                    result += arr4[j];
                }else{
                    break;
                }
            }
            temp1 = result;
            result= "";
        }
        return temp1;
    }
}