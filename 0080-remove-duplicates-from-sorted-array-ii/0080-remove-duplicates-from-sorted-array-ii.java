class Solution {
    public int removeDuplicates(int[] nums) {
        List<Integer> res=new ArrayList<>();

        int l=0,c=0;
        for(int i=0;i<nums.length;i++){
            if(nums[l]==nums[i] && c<2){
                c++;
                res.add(nums[i]);
            }
            else if(nums[l]!=nums[i]){
                l=i;
                c=1;
                res.add(nums[i]);
            }
        }
        for(int i=0;i<res.size();i++){
            nums[i]=res.get(i);
        }
        return res.size();
    }
}