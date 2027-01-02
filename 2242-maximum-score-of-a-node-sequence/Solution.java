class Solution {
    public int maximumScore(int[] scores, int[][] edges) {
        List<List<Integer>> list = new ArrayList<>(); 
        int n = scores.length; 
        for(int i = 0; i < n; i++){
            list.add(new ArrayList<>());
        }
        for(int[] i: edges){
            int u = i[0];
            int v = i[1];
            list.get(u).add(v);
            list.get(v).add(u);
        }
        for(List<Integer> l : list){
            l.sort((a, b) -> Integer.compare(scores[b], scores[a]));

            while(l.size() > 3){
                l.remove(l.size() - 1);
            }
        }

        
        int max = -1;
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            int sc = 0; 
            boolean flag = false;
            for(int a : list.get(u)){
                int mx = -1;
                for(int b : list.get(v)){
                    if(a != v && b != u && a != b){
                        mx = Math.max(mx, scores[b]);
                        flag = true;
                    }
                }
                if(mx != -1){
                    sc = Math.max(sc, mx + scores[a]);
                }
            }
            if(flag)
                max = Math.max(max, sc + scores[u] + scores[v]);
        }
        return max;
    }
}