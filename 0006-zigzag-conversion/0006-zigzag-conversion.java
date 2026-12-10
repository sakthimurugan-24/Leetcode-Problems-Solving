class Solution {
    public String convert(String s, int numRows) {
        if(numRows==1) return s;
        
        List<StringBuilder> sb=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            sb.add(new StringBuilder());
        }
        int st=0;
        boolean loss=false;
        for(char ch : s.toCharArray()){
            sb.get(st).append(ch);
            if(st==0||st==numRows-1){
                loss=!loss;
               
            }
             st+=loss?1:-1;
        }
        StringBuilder sm=new StringBuilder();
        for(StringBuilder i:sb){
            sm.append(i);
        }
        return sm.toString();
    }
}