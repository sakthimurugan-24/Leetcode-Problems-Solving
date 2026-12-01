class Solution {
    public int addDigits(int num) {
        int s=0,k=num;
        while(k!=2 && k>9){
            s=0;
            while(k>0){
                s=s+(k%10);
                k=k/10;
            }
            k=s;
            
        }
        return k;
    }
}