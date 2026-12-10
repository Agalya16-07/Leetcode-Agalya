// Last updated: 12/10/2026, 10:12:28 AM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        int n = nums.length;
4        List<List<Integer>> result = new ArrayList<>();
5        Arrays.sort(nums);
6        for(int i=0; i<n-2; i++){
7            if(i>0 && nums[i]==nums[i-1]){
8                continue;
9            }
10            int l=i+1;
11            int r=n-1;
12            while(l<r){
13            int sum=nums[i]+nums[l]+nums[r];
14            if(sum==0){
15                result.add(Arrays.asList(nums[i],nums[l],nums[r]));
16                l++;
17                r--;
18                while(l<r && nums[l]==nums[l-1]){
19                    l++;
20                }
21                while(l<r && nums[r]==nums[r+1]){
22                    r--;
23                }
24            }else if(sum<0){
25                l++;
26            }else{
27                r--;
28            }
29        }
30        }
31        return result;
32    }
33}