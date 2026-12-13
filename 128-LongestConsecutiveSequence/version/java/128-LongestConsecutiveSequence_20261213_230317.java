// Last updated: 12/13/2026, 11:03:17 PM
1class Solution {
2    public int longestConsecutive(int[] nums) {
3        HashSet<Integer> hs = new HashSet<>();
4        for(int num:nums){
5            hs.add(num);
6        }
7        int ml=0;
8        for(int num:hs){
9            if(!hs.contains(num-1)){
10                int cs=num;
11                int c=1;
12            
13            while(hs.contains(cs+1)){
14                cs++;
15                c++;
16            }
17            
18            ml=Math.max(ml,c);
19            }
20        }
21        return ml;
22    
23    }
24}