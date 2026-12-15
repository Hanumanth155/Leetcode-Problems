class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for(char i : s.toCharArray()){
            if(!st.isEmpty()&&st.peek()==i){
                st.pop();
            }else{
                st.push(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char x : st){
            sb.append(x);
        }
        return sb.reverse().toString();
    }
}