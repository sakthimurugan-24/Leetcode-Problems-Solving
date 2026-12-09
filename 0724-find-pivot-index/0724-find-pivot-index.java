class Solution {
    public int pivotIndex(int[] nums) {
        int r=0;
        for(int i=0;i<nums.length;i++){
            r+=nums[i];
        }
        int l=0;
        for(int i=0;i<nums.length;i++){
            l+=nums[i];
            if(l==r) return i;
            r-=nums[i];
        }
        return -1;
    }
}