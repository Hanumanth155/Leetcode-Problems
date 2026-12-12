class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] psum=new long[nums.length];
        long[] ssum=new long[nums.length];
        psum[0]=nums[0];
        ssum[nums.length-1]=nums[nums.length-1];
        for(int i=1;i<nums.length;i++){
            psum[i]=psum[i-1]+nums[i];
        }
        for(int i=nums.length-2;i>=0;i--){
            ssum[i]=nums[i]+ssum[i+1];
        }
        long minDiff = Integer.MAX_VALUE;
        int n = nums.length;
        int index = 0;
        for(int i=0;i<n;i++){
            long sum1 = psum[i]/(i+1);
            long sum2=0;
            if(i!=n-1){
                 sum2 = ssum[i+1]/(n-(i+1));
            }           
            long diff = Math.abs(sum1-sum2);
            if(diff<minDiff){
                minDiff = diff;
                index=i;
            }
        }
        return index;
    }
}