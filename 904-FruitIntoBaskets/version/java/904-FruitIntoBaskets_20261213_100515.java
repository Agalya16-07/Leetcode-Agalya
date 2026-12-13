// Last updated: 12/13/2026, 10:05:15 AM
1class Solution {
2    public int totalFruit(int[] fruits) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        int l=0,max=0;
5        for(int r=0; r<fruits.length; r++){
6            map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
7            while(map.size()>2){
8                map.put(fruits[l],map.get(fruits[l])-1);
9                if(map.get(fruits[l])==0){
10                    map.remove(fruits[l]);
11                }
12                l++;
13
14            }
15            max=Math.max(max,r-l+1);
16        }
17        return max;
18    }
19}