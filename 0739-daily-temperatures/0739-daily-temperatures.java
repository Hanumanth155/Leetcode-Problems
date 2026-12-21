class Solution {
    public int[] dailyTemperatures(int[] t) {
        int[] res= new int[t.length];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i=t.length-1;i>=0;i--){
            while(!st.isEmpty()&&t[st.peek()]<=t[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=0;
            }
            if(!st.isEmpty()){
                res[i]=st.peek()-i;
            }
            st.push(i);      
        }
        return res;
    }
}