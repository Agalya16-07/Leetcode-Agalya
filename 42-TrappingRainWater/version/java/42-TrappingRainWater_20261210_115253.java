// Last updated: 12/10/2026, 11:52:53 AM
1class Solution {
2    public int trap(int[] height) {
3        int l=0; 
4        int r=height.length-1;
5        int tot=0;
6        int lm=0,rm=0;
7        while(l<r){
8            if(height[l]<height[r]){
9                if(height[l]>=lm){
10                    lm=height[l];
11                }else{
12                    tot+=lm-height[l];
13                }
14                l++;
15            }else{
16                if(height[r]>=rm){
17                    rm=height[r];
18                }else{
19                    tot+=rm-height[r];
20                }
21                r--;
22            }
23        }
24        return tot;
25    }
26}