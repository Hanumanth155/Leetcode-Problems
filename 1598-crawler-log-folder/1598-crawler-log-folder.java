class Solution {
    public int minOperations(String[] logs) {
        Deque<String> st = new ArrayDeque<>();
        for(String i : logs){
            if(!st.isEmpty()&&i.equals("../")){
                st.pop();
            }else if(i.equals("./")){
                continue;
            }else{
                if(i.equals("../")){
                    continue;
                }
                st.push(i);
            }
        }
        return st.size();
    }
}