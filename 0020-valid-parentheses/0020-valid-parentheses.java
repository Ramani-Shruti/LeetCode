class Solution {
    public boolean isValid(String s) {
        boolean valid = true;
        Stack<Character> stack = new Stack<>();
        for(int i = 0;i<s.length();i++)
        {
            char c = s.charAt(i);
            if( c == '('|| c == '{'|| c == '[')
            {
                stack.push(c);
            }
            else{
                 if(stack.empty())
                {
                    return false;
                }
                char v = stack.pop();
                if(s.charAt(i) == ')')
                {
                    if(v != '(')
                    {
                        valid = false;
                    }
                }
                else if(s.charAt(i) == '}')
                {
                    if(v != '{')
                    {
                        valid = false;
                    }
                } 
                else
                {
                    if(v != '[')
                    {
                        valid = false;
                    }
                }

            }
        }
        if(!stack.empty())
        {
            valid = false;
        }
        return valid;
    }
}