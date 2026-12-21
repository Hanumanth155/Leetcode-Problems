class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] updated = new int[n+n];
        int index=0;
        for(int i : nums){
            updated[index++]=i;
        }
        for(int i : nums){
            updated[index++]=i;
        }
        int[] res = new int[updated.length];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i=updated.length-1;i>=0;i--){
            while(!st.isEmpty()&&updated[st.peek()]<=updated[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=-1;
            }
            if(!st.isEmpty()){
                res[i]=updated[st.peek()];
            }
            st.push(i);
        }

        for(int i=0;i<nums.length;i++){
            nums[i]=res[i];
        }
        return nums;
    }
}