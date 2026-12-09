class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> st=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            st.add(nums1[i]);
        }
        List<Integer>arr=new ArrayList<>();
        for(int i=0;i<nums2.length;i++){
            if(st.contains(nums2[i])){
                arr.add(nums2[i]);
                st.remove(nums2[i]);
            }

        }
        int[] ans=new int[arr.size()];
        for(int i=0;i<arr.size();i++){
            ans[i]=arr.get(i);
        }
        return ans;
    }
}