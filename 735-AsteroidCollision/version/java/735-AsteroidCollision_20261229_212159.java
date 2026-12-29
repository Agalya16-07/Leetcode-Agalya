// Last updated: 12/29/2026, 9:21:59 PM
1class Solution {
2    public int[] asteroidCollision(int[] asteroids) {
3        Stack<Integer>  st = new Stack<>();
4        for(int asteroid:asteroids){
5            boolean alive = true;
6            while(alive && asteroid < 0 && !st.isEmpty() && st.peek()>0){
7                if(st.peek()<-asteroid){
8                    st.pop();
9                }else if(st.peek()==-asteroid){
10                    st.pop();
11                    alive=false;
12                }else{
13                    alive=false;
14                }
15            }
16            if(alive){
17                st.push(asteroid);
18            }
19        }
20        int[] result = new int[st.size()];
21        for(int i=0; i<st.size(); i++){
22            result[i]=st.get(i);
23        }
24        return result;
25
26        
27
28    }
29}