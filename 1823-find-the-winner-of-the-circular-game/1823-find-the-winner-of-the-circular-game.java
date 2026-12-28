class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new ArrayDeque<>();
        int count=0;
        for(int i=1;i<=n;i++){
            q.offer(i);
        }
        while(q.size()!=1){
            int val = q.poll();
            count++;
            if(count<k){
                q.offer(val);                
            }else{
                count=0;
            }
        }
        return q.poll();
    }
}