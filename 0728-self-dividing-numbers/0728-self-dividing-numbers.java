class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> res=new ArrayList<>();
        while(left<=right){
            int count=0;
            if(left<=9){
                res.add(left);
                left++;
            }
            else if(left%10==0 || left%1000==0) {
                left++;
                continue;
            }
            
            else{
                int l=left;
            while(l>0){
                int d=l%10;
                if(d==0 || left%d!=0) {
                    count=1;
                    
                    break;
            }
            l=l/10;
           
            }
             if(count==0) res.add(left);
            left++;
            }
            
        }
        return res;
    }
}