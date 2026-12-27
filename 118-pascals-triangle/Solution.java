class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list.add(new ArrayList<>());
        }
        list.get(0).add(1);
        if(n == 1) return list;
        for(int i = 1; i < n; i++){
            list.get(i).add(1);
            for(int j = 1; j < i; j++){
                list.get(i).add(list.get(i - 1).get(j - 1) + list.get(i - 1).get(j));
            }
            list.get(i).add(1);
        }
        return list;
    }
}