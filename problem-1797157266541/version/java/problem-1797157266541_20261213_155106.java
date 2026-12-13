// Last updated: 12/13/2026, 3:51:06 PM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet<Integer> hs = new HashSet<>();
4        HashSet<Integer> hss = new HashSet<>();
5        for(int num:nums1){
6            hs.add(num);
7
8        }
9        for(int num:nums2){
10            if(hs.contains(num)){
11                hss.add(num);
12            }
13        }
14        int[] ans = new int[hss.size()];
15        int i=0;
16        for(int num:hss){
17            ans[i++]=num;
18        }
19        return ans;
20    }
21}