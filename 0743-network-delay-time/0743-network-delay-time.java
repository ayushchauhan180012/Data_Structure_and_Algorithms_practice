
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : times){
            int u = edge[0] - 1;
            int v = edge[1] - 1;
            int w = edge[2];

            adj.get(u).add(new int[]{v, w});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        dist[k-1] = 0;
        pq.add(new int[]{k-1, 0});

        while(!pq.isEmpty()){

            int[] curr = pq.poll();

            int node = curr[0];
            int distance = curr[1];

            if(distance > dist[node]){
                continue;
            }

            for(int[] edge : adj.get(node)){

                int neigh = edge[0];
                int weight = edge[1];

                if(distance + weight < dist[neigh]){

                    dist[neigh] = distance + weight;

                    pq.add(new int[]{neigh, dist[neigh]});
                }
            }
        }

        int max = 0;

        for(int d : dist){

            if(d == Integer.MAX_VALUE){
                return -1;
            }

            max = Math.max(max, d);
        }

        return max;
    }
}
