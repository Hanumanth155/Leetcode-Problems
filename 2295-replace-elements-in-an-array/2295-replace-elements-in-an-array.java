class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> h = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            h.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int existVal = operations[i][0];
            int newVal = operations[i][1];
            if(h.containsKey(existVal)){
                int index = h.get(existVal);
                h.remove(existVal);
                h.put(newVal,index);
                nums[index]=newVal;
            }
        }
        return nums;
    }
}