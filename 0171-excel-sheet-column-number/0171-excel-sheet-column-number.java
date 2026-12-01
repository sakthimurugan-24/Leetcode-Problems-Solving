class Solution {
    public int titleToNumber(String columnTitle) {
        Map<Character,Integer> mp=new HashMap<>();
        int j=1;
        for(char i='A';i<='Z';i++){
            mp.put(i,j);
            j++;
        }
        int res=0;
        for(int i=0;i<columnTitle.length();i++){
            res=res*26+mp.get(columnTitle.charAt(i));
        }
        
        return res;
    }
}