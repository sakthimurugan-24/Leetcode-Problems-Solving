class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int r=x,s=0;
        while(r>0){
            s=s+(r%10);
            r=r/10;
        }
        if(x%s==0) return s;
        else return -1;
    }
}