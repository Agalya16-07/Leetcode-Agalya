// Last updated: 12/23/2026, 7:07:11 PM
1class Solution {
2    public int orangesRotting(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5        Queue<int[]> q=new LinkedList<>();
6        int time=0;
7        int fresh=0;
8        for(int i=0; i<m; i++){
9            for(int j=0; j<n; j++){
10                if(grid[i][j]==2)
11                q.add(new int[]{i,j});
12                else if(grid[i][j]==1)
13                fresh++;
14            }
15        }
16        int[][] directions={{-1,0},{1,0},{0,-1},{0,1}};
17        while(!q.isEmpty() && fresh>0){
18            int size=q.size();
19            for(int i=0; i<size; i++){
20                int[] curr = q.poll();
21                int r=curr[0];
22                int c=curr[1];
23                for(int[] d:directions){
24                int nr=r+d[0];
25                int nc=c+d[1];
26                if(nc>=0 && nr>=0 && nr<m && nc<n && grid[nr][nc]==1){
27                    grid[nr][nc]=2;
28                    q.add(new int[]{nr,nc});
29                    fresh--;
30                }
31            }
32            }
33            time++;
34        }
35        return fresh==0?time:-1;
36
37    }
38}