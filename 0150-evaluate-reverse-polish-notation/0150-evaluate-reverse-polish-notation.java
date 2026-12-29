class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            String c = tokens[i];
            // if (c.equals("+") || c.equals("-") || c.equals("*") || c.equals("/")) {

            switch (c) {
                case "+":
                    int s = stack.pop();
                    int f = stack.pop();
                    int r = f + s;
                    stack.push(r);
                    break;
                case "-":
                    s = stack.pop();
                    f = stack.pop();
                    r = f - s;
                    stack.push(r);
                    break;

                case "*":
                    s = stack.pop();
                    f = stack.pop();
                    r = f * s;
                    stack.push(r);
                    break;

                case "/":
                    s = stack.pop();
                    f = stack.pop();
                    r = f / s;
                    stack.push(r);
                    break;
                default:
                    stack.push(Integer.parseInt(c));
                    break;

            }
            // } else {
            //     stack.push(Integer.parseInt(c));
            // }
        }
        return stack.peek();
    }
}