

class Solution {
    public int calPoints(String[] operations) {
        java.util.Stack<Integer> stack = new Stack<>();

        for (String op : operations) {
            if (op.equals("C")) {
                stack.pop();
            }
            else if (op.equals("D")) {
                stack.push(2 * stack.peek());
            }
            else if (op.equals("+")) {
                int first = stack.pop();
                int second = stack.peek();

                int sum = first + second;

                stack.push(first); // restore
                stack.push(sum);
            }
            else {
                stack.push(Integer.parseInt(op));
            }
        }

        int total = 0;
        while (!stack.isEmpty()) {
            total += stack.pop();
        }

        return total;
    }
}