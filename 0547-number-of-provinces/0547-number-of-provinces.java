class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int res = 0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                traversal(isConnected, n, i, visited);
                res++;
            }
        }
        return res;
    }

    public void traversal(int[][] arr,int n, int node,boolean[] visited){
        visited[node] = true;

        for(int k=0;k<n;k++){
            if(arr[node][k]==1 && visited[k]==false){
                traversal(arr,n,k,visited);
            }
        }
    }
}