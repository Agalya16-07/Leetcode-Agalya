// Last updated: 12/22/2026, 9:34:58 AM
1class Solution {
2    public int largestRectangleArea(int[] heights) {
3        int n = heights.length;
4        int max=0;
5        Stack<Integer> st = new Stack<>();
6        for(int i=0; i<=n; i++){
7            int curr = (i==n)?0:heights[i];
8            while(!st.isEmpty() && curr<heights[st.peek()]){
9                int h = heights[st.pop()];
10                int width;
11                if(st.isEmpty()){
12                    width=i;
13                }else{
14                    width=i-st.peek()-1;
15                }
16                int area = h*width;
17                max=Math.max(area,max);
18
19            }
20            st.push(i);
21        }
22        return max;
23    }
24}