// Last updated: 12/10/2026, 11:40:34 AM
1class Solution {
2    public int trap(int[] height) {
3        int n=height.length;
4         int l=0;
5         int r=n-1;
6         int tot=0;
7         int lm=0;
8         int rm=0;
9         while(l<r){
10            if(height[l]<height[r]){
11                if(height[l]>=lm){
12                    lm=height[l];
13                }
14                else{
15                    tot += lm-height[l];
16                }
17                l++;
18            }
19            else{
20                if(height[r]>=rm){
21                    rm = height[r];
22                }
23                else{
24                    tot += rm-height[r];
25                }
26                r--;
27            }
28         }
29         return tot;
30    }
31}