class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        int val1,val2;
        for(String s : tokens){
        switch(s){
            case "+": {
                val1=st.pop();
                val2=st.pop();
                st.push(val1+val2);
                break;
            }case "-": {
                val1=st.pop();
                val2=st.pop();
                st.push(val2-val1);
                break;
            }case "*": {
                val1=st.pop();
                val2=st.pop();
                st.push(val1*val2);
                break;
            }case "/": {
                val1=st.pop();
                val2=st.pop();
                st.push(val2/val1);
                break;
            }default : {
                st.push(Integer.parseInt(s));
                break;
            }
        }
        } 
        return st.peek();
    }
}