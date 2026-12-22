class Solution {
    public int countStudents(int[] s, int[] sand) {
        Deque<Integer> q = new ArrayDeque<>();
        for(int i : s){
            q.offer(i);
        }
        int top=0;
        int count=0;
        while(!q.isEmpty()){
            if(q.peek()==sand[top]){
                q.poll();
                top++;
                count=0;
            }else{
                q.offer(q.poll());
                count++;
            }
            if(count==q.size()){
                break;
            }
        }
        return q.size();
    }
}