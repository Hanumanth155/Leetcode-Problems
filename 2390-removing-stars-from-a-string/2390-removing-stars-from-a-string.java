class Solution {
    public String removeStars(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if(!st.isEmpty()&&c=='*'){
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