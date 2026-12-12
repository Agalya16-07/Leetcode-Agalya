// Last updated: 12/12/2026, 4:11:42 PM
1class Solution {
2    public boolean checkInclusion(String s1, String s2) {
3        int n = s1.length();
4        int m = s2.length();
5        int[] s1count = new int[26];
6        int[] s2count = new int[26];
7        if(n>m){
8            return false;
9        }
10        for(int i=0; i<n; i++){
11            s1count[s1.charAt(i)-'a']++;
12            s2count[s2.charAt(i)-'a']++;}
13            if(Arrays.equals(s1count,s2count)){
14                return true;
15            }
16
17        
18        for(int i=n; i<m; i++){
19            s2count[s2.charAt(i)-'a']++;
20            s2count[s2.charAt(i-n)-'a']--;
21            if(Arrays.equals(s1count,s2count)){
22                return true;
23            }
24        }    
25        
26        return false;
27    }
28}