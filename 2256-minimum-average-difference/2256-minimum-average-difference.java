class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pre=new long[n];
        pre[0]=nums[0];
        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+nums[i];
        }
        int j=n-1,idx=0;
        long mn=Long.MAX_VALUE,ans=0;
        for(int i=0;i<n;i++){
            long lm=pre[i]/(i+1);
            long rm=i==j?0:(pre[j]-pre[i])/(j-i);
            ans=Math.abs(lm-rm);
            if(mn>ans) {
                idx=i;
            mn=Math.min(mn,ans);
            }

        }
        return idx;
    }
}