class Solution {
    public String makeGood(String s) {
        if(s.length()==1){
            return s;
        }
        Deque<Character> st = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if(!st.isEmpty()&&Math.abs(c-st.peek())==32){
                st.pop();
            }else{
                st.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char i : st){
            sb.append(i);
        }
        return sb.reverse().toString();
    }
}