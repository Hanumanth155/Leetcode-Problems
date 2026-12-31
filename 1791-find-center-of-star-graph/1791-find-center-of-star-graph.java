class Solution {
    public int findCenter(int[][] edges) {
        HashSet<Integer> h = new HashSet<>();
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[i].length;j++){
                if(h.contains(edges[i][j])){
                    return edges[i][j];
                }else{
                    h.add(edges[i][j]);
                }
            }
        }
        return 0;
    }
}