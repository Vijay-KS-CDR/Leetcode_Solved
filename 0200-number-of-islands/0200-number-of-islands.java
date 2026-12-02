class Solution {
    public int numIslands(char[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int c = 0;
        int x[]={0,0,1,-1};
        int y[]={1,-1,0,0};
        ArrayList<int[]> lst = new ArrayList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]=='1'){
                    lst.add(new int[]{i,j});
                }
            }
        }
        boolean visited[][]=new boolean[n][m];
        for(int []a:lst){
            int i=a[0];
            int j=a[1];
            if(visited[i][j]==true){
                continue;
            }
            q.add(a);
            visited[i][j]=true;
            c++;
            while(!q.isEmpty()){
                int []arr=q.poll();
                int u = arr[0];
                int v = arr[1];
                for(int vi = 0; vi < 4 ; vi++){
                    int ni = u+x[vi];
                    int ny = v+y[vi];
                    if(ni>=0 && ni<n && ny>=0 && ny<m && visited[ni][ny]==false && grid[ni][ny]=='1'){
                        visited[ni][ny]=true;
                        q.add(new int[]{ni,ny});
                    }
                }
            }
        }
        return c;
    }
}