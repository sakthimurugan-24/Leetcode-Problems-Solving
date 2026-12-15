class Solution {
    public boolean canPartition(int[] nums) {
        int pre=0;
        for(int i=0;i<nums.length;i++){
            pre=pre+nums[i];

        }
        if(pre%2!=0){
            return false;
        }
        int t=pre/2;
        boolean[] dp=new boolean[t+1];
        dp[0]=true;
        for(int i: nums){
            for(int j=t;j>=i;j--){
                dp[j]=dp[j]||dp[j-i];
            }
        }
        return dp[t];
    }
}