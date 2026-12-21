// Last updated: 12/21/2026, 11:30:14 PM
1class Solution {
2    public int largestRectangleArea(int[] heights) {
3        int n = heights.length;
4        int max=0;
5        Stack<Integer> st = new Stack<>();
6        for(int i=0; i<=n; i++){
7            int curr = (i==n)?0:heights[i];
8            while(!st.isEmpty() && curr<heights[st.peek()]){
9                int h = heights[st.pop()];
10                int w;
11                if(st.isEmpty())
12                w=i;
13                else
14                w=i-st.peek()-1;
15               
16                int area = w*h;
17                max=Math.max(area,max);
18            }
19              st.push(i);
20        }
21        return max;
22    }
23}