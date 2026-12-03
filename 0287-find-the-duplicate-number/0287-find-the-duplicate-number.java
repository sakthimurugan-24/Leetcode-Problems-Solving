class Solution {
    public int findDuplicate(int[] nums) {
        boolean[] res=new boolean[nums.length+1];

        for(int i=0;i<nums.length;i++){
                if(res[nums[i]]) return nums[i];
                else res[nums[i]]=true;    
        }
        return 0;
    }
}