// Last updated: 12/13/2026, 3:33:09 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        for(int i=0; i<nums.length; i++){
5            int c=target-nums[i];
6            if(map.containsKey(c)){
7                return new int[]{map.get(c),i};
8            }
9            map.put(nums[i],i);
10        }
11        return new int[]{};
12    }
13}
14