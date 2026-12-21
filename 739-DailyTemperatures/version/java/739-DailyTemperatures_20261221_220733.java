// Last updated: 12/21/2026, 10:07:33 PM
1class Solution {
2    public int[] dailyTemperatures(int[] temperatures) {
3        int n = temperatures.length;
4        int[] ans = new int[n];
5        Stack<Integer> st = new Stack<>();
6        for(int i=n-1; i>=0; i--){
7        while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i]){
8            st.pop();
9        }
10        if(!st.isEmpty()){
11            ans[i]=st.peek()-i;
12        }
13        st.push(i);
14
15        }
16        return ans;
17    }
18}