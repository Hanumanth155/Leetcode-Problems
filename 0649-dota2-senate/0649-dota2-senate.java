class Solution {
    public String predictPartyVictory(String s) {
        Deque<Integer> rad = new ArrayDeque<>();
        Deque<Integer> dir = new ArrayDeque<>();
        int n = s.length();
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='R'){
                rad.offer(i);
            }else{
                dir.offer(i);
            }
        }
        while(!rad.isEmpty()&&!dir.isEmpty()){
            int r = rad.poll();
            int d = dir.poll();
            if(r<d){
                rad.offer(r + n);
            }else{
                dir.offer(d + n);
            }
        }
        if(!rad.isEmpty()){
            return "Radiant";
        }
        return "Dire";
    }
}