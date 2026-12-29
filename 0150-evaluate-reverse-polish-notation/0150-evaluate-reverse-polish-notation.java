class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            String c = tokens[i];
            if (c.equals("+") || c.equals("-") || c.equals("*") || c.equals("/")) {
                int s = stack.pop();
                int f = stack.pop();
                switch (c) {
                    case "+":
                        int r = f + s;
                        stack.push(r);
                        break;
                    case "-":
                        r = f - s;
                        stack.push(r);
                        break;

                    case "*":
                        r = f * s;
                        stack.push(r);
                        break;

                    case "/":
                        r = f / s;
                        stack.push(r);
                        break;
                  

                }
            } else {
                stack.push(Integer.parseInt(c));
            }
        }
        return stack.peek();
    }
}