class Solution {
    public String addBinary(String a, String b) {

        int i = a.length() - 1;
        int j = b.length() - 1;

        boolean carry = false;

        StringBuilder sum = new StringBuilder();

        while (i >= 0 || j >= 0 || carry) {

            char x = '0';
            char y = '0';

            if (i >= 0) {
                x = a.charAt(i);
                i--;
            }

            if (j >= 0) {
                y = b.charAt(j);
                j--;
            }

            if (x == '0' && y == '0' && !carry) {
                sum.append('0');
                carry = false;
            }
            else if (x == '0' && y == '0' && carry) {
                sum.append('1');
                carry = false;
            }
            else if (x != y && !carry) {
                sum.append('1');
                carry = false;
            }
            else if (x != y && carry) {
                sum.append('0');
                carry = true;
            }
            else if (x == '1' && y == '1' && !carry) {
                sum.append('0');
                carry = true;
            }
            else {
                sum.append('1');
                carry = true;
            }
        }

        return sum.reverse().toString();
    }
}