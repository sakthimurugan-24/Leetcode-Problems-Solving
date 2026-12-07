class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> st=new HashSet<>();

        int l=0;
        int mx=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            while(st.contains(ch)){
                st.remove(s.charAt(l));
                l++;
            }
            st.add(ch);
            mx=Math.max(mx,i-l+1);
        }
        return mx;
    }
}