// Last updated: 12/18/2026, 11:47:36 AM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> st = new Stack<>();
4        for(int i=0; i<s.length(); i++){
5            char ch = s.charAt(i);
6            if(ch=='(' || ch=='[' || ch=='{'){
7                st.push(ch);
8            }else{
9                if(st.isEmpty()){
10                    return false;
11                }
12                    char top=st.peek();
13                    if((ch==')' && top=='(') || (ch==']' && top=='[') || (ch=='}' && top=='{')){
14                        st.pop();
15                    }else{
16                        return false;
17                    }
18                }
19            }
20           
21        
22         return st.isEmpty();
23    }
24}