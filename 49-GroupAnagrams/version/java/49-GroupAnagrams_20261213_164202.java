// Last updated: 12/13/2026, 4:42:02 PM
1class Solution {
2    public List<List<String>> groupAnagrams(String[] s) {
3        HashMap<String ,List<String>> map = new HashMap<>();
4        for(String word:s){
5            char[] ch = word.toCharArray();
6            Arrays.sort(ch);
7            String key = new String(ch);
8            map.putIfAbsent(key,new ArrayList<>());
9            map.get(key).add(word);
10
11
12        }
13        return new ArrayList<>(map.values());
14
15    }
16}