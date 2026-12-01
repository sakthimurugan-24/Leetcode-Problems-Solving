class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> qu=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            qu.offer(nums[i]);
        }
        for(int i=0;i<nums.length-k;i++){
            qu.poll();
        }
        return qu.poll();
    }
}