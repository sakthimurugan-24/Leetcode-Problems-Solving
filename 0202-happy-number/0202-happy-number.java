class Solution {
    public boolean isHappy(int n) {
        int d=0;
        
        while(n!=1 && n>9){
            d=0;
            while(n>0){
                int l=n%10;
                d=d+l*l;
                n=n/10;
            }
            n=d;
    }
    return n==1 || n==7 ;
    }
}