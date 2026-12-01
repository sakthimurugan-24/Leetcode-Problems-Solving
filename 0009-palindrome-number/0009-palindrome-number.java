class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        if(x==0) return true;
        int l=x;
        int k=0;
        while(l>0){
            k=k*10+(l%10);
            l=l/10;
        }
        if(k==x) return true;
        else return false;
    }
}