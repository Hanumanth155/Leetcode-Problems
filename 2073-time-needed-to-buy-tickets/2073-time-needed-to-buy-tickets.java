class Solution {
    public int timeRequiredToBuy(int[] t, int k) {
        Deque<Integer> q = new ArrayDeque<>();
        for(int i=0;i<t.length;i++){
            q.offer(i);
        }
        System.out.println(q);
        int count=0;
        while(true){
            if(k==q.peek()&&t[k]==0){
                break;
            }
            if(t[q.peek()]>=1){
                t[q.peek()]=t[q.peek()]-1;
                count++;
                if(t[q.peek()]>0){
                    q.offer(q.poll());
                }           
            }else{
                q.poll();
            }
        }
        return count;
    }
}