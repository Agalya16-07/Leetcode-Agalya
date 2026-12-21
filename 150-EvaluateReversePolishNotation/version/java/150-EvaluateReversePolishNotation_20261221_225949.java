// Last updated: 12/21/2026, 10:59:49 PM
1class Solution {
2    public int evalRPN(String[] tokens) {
3        Stack<Integer> st = new Stack<>();
4        for(String num:tokens){
5            if(num.equals("+")||num.equals("-")||num.equals("*")||num.equals("/")){
6                int b=st.pop();
7                int a=st.pop();
8                int res=0;
9                if(num.equals("+"))
10                res=a+b;
11                else if(num.equals("-"))
12                res=a-b;
13                else if(num.equals("*"))
14                res=a*b;
15                else if(num.equals("/"))
16                res=a/b;
17                st.push(res);
18                
19            }else{
20                st.push(Integer.parseInt(num));
21            }
22        }
23        return st.pop();
24    }
25}