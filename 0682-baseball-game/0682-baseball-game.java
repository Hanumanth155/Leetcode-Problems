class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> st = new ArrayDeque<>();
        for(String i : operations){
            if(!st.isEmpty()&&i.equals("C")){
                st.pop();
            }else if(i.equals("D")){
                st.push(st.peek()*2);
            }else if(i.equals("+")){
                int value1=st.peek();
                st.pop();
                int value2=st.peek();
                st.push(value1);
                st.push(value1+value2);
            }else{
                st.push(Integer.parseInt(i));
            }
        }
        int sum = 0;
        for(int i : st){
            sum+=i;
        }
        return sum;
    }
}