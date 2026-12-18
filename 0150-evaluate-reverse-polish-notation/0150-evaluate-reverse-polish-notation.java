class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        int val1,val2;
        for(String s : tokens){
            if(s.equals("+")){
                val1=st.pop();
                val2=st.pop();
                st.push(val1+val2);
            }else if(s.equals("-")){
                val1=st.pop();
                val2=st.pop();
                st.push(val2-val1);
            }else if(s.equals("*")){
                val1=st.pop();
                val2=st.pop();
                st.push(val1*val2);
            }else if(s.equals("/")){
                val1=st.pop();
                val2=st.pop();
                st.push(val2/val1);
            }else{
                st.push(Integer.parseInt(s));
            }
        }
        return st.peek();
    }
}