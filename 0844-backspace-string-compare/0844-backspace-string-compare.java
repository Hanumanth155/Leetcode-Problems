class Solution {
    public boolean backspaceCompare(String s, String t) {
        Deque<Character> st1 = new ArrayDeque<>();
        Deque<Character> st2 = new ArrayDeque<>();
        for(char i : s.toCharArray()){
            if(!st1.isEmpty()&&i=='#'){
                st1.pop();
            }else{
                if(i=='#'){
                continue;
                }
                st1.push(i);
            }
        }
        for(char i : t.toCharArray()){
            if(!st2.isEmpty()&&i=='#'){
                st2.pop();
            }else{
                if(i=='#'){
                continue;
                }
                st2.push(i);
            }
        }
        while(!st1.isEmpty()&&!st2.isEmpty()){
            if(st1.peek()!=st2.peek()){
                return false;
            }
            st1.pop();
            st2.pop();
        }
        if(!st1.isEmpty() || !st2.isEmpty()){
            return false;
        }
        return true;
    }
}