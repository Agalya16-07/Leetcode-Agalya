// Last updated: 12/11/2026, 9:38:25 AM
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int l=0;
4        int sum=0;
5        int min = Integer.MAX_VALUE;
6        for(int r=0; r<nums.length; r++){
7            sum+=nums[r];
8            while(sum>=target){
9                min = Math.min(min,r-l+1);
10                sum-=nums[l];
11                l++;
12            }
13        }
14        return min==Integer.MAX_VALUE?0:min;
15    }
16}