class Solution {
    public boolean isValid(String s) 
    {
        Stack<Character>stack=new Stack<>();
        boolean flag=true;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='[')
            stack.push(s.charAt(i));
            else
            {
                if(stack.isEmpty())
                return false;
                char c2=s.charAt(i);
                char c1=stack.pop();
                if(c1=='(' && c2==')')
                flag=true;
                else if(c1=='{' && c2=='}')
                flag=true;
                else if(c1=='[' && c2==']')
                flag=true;
                else{
                    return false;
                }
                
            }
        }
        return stack.isEmpty();  
    }
}
