// Last updated: 12/11/2026, 6:56:03 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> hs = new HashSet<>();
4        for(int n:nums){
5            if(hs.contains(n)){
6                return true;
7            }
8            hs.add(n);
9        }
10        return false;
11    }
12}