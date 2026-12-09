class Solution {
    public String addBinary(String a, String b) {

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        StringBuilder sum = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {

            int x = 0;
            int y = 0;

            if (i >= 0) {
                x = a.charAt(i--) - '0';
            }

            if (j >= 0) {
                y = b.charAt(j--) - '0';
            }

            if (x == 1 && y == 1 && carry == 1) {
                sum.append(1);
                carry = 1;
            }
            else if (x == 1 && y == 1 && carry == 0) {
                sum.append(0);
                carry = 1;
            }
            else if (x + y + carry == 2) {
                sum.append(0);
                carry = 1;
            }
            else if (x + y + carry == 1) {
                sum.append(1);
                carry = 0;
            }
            else {
                sum.append(0);
                carry = 0;
            }
        }

        return sum.reverse().toString();
    }
}