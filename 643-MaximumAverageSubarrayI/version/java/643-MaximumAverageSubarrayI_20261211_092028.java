// Last updated: 12/11/2026, 9:20:28 AM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        int sum=0;
4        int max=0;
5        //first window
6        for(int i=0; i<k; i++){
7            sum+=nums[i];
8        }
9        max=sum;
10        //sliding window
11        for(int i=k; i<nums.length; i++){
12            sum=sum+nums[i]-nums[i-k];
13            max=Math.max(max,sum);
14        }
15        return (double)max/k;
16
17    }
18}