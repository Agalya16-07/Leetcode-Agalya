// Last updated: 12/23/2026, 9:21:40 AM
1class RecentCounter {
2    
3    Queue<Integer> q = new LinkedList<>();
4    public int ping(int t){
5        q.offer(t);
6        while(q.peek()<t-3000){
7            q.poll();
8        }
9        return q.size();
10    }
11}