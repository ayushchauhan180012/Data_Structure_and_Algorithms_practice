class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String ,Integer> map = new HashMap<>();

        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {
            if (!map.get(a).equals(map.get(b))) {
                return Integer.compare(map.get(a), map.get(b));
            }

            return b.compareTo(a);
        });

        for(String str : words){
            map.put(str , map.getOrDefault(str, 0) + 1);
        }

        for(String str : map.keySet()){
            pq.add(str);

            if(pq.size()>k){
                pq.poll();
            }
        }

        List<String> ans = new ArrayList<>();
        for(int i=0;i<k;i++){
            ans.add(pq.poll());
        }

        Collections.reverse(ans);
        return ans;
    }
}