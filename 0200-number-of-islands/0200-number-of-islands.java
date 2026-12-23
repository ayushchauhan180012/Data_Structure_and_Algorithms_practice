class Solution {
    int[] x = {-1,1,0,0};
    int[] y = {0,0,-1,1};
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int res = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(visited[i][j]==false && grid[i][j]=='1'){
                    backtrack(grid,i,j,n,m,visited);
                    res++;
                }
            }
        }
        return res;
    }

    public boolean valid(int i, int j, int n, int m){
        return i<n && i>=0 && j>=0 && j<m;
    }

    public void backtrack(char[][] grid,int i, int j, int n, int m, boolean[][] visited){
        visited[i][j]=true;

        for(int k=0;k<4;k++){
            int row = i + x[k];
            int col = j + y[k];

            if(valid(row,col,n,m)  && visited[row][col]==false && grid[row][col]=='1'){
                backtrack(grid, row, col, n, m, visited);
            }
        }
    }
}