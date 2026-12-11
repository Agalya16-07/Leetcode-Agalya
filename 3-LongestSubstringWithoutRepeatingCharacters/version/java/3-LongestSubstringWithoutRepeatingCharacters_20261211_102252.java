// Last updated: 12/11/2026, 10:22:52 AM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        int l=0;
4        int max=0;
5        HashSet<Character> hs = new HashSet<>();
6        for(int r=0; r<s.length(); r++){
7            while(hs.contains(s.charAt(r))){
8                hs.remove(s.charAt(l));
9                l++;
10            }
11            hs.add(s.charAt(r));
12            max=Math.max(max,r-l+1);
13        }
14        return max;
15    }
16}