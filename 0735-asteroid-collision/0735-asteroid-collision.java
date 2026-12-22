class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        for(int i : asteroids){
            boolean flag=true;
            while(flag&&!st.isEmpty()&&st.peek()>0&&i<0){
                if(st.peek()< -(i)){
                    st.pop();
                }else if(st.peek() == -(i)){
                    st.pop();
                    flag=false;
                }else{
                    flag=false;
                }
            }
            if(flag){
                st.push(i);
            }
        }
        int[] res = new int[st.size()];
        int index=res.length-1;
        while(!st.isEmpty()){
            res[index--]=st.pop();
        }
        return res;
    }
}