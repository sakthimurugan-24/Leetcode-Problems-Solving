class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int gt=0,ct=0;
        for(int i=0;i<gas.length;i++){
            gt+=gas[i];
            ct+=cost[i];
        }
        if(gt<ct){
            return -1;
        }
        int cg=0,t=0;
        for(int i=0;i<gas.length;i++){
            cg+=gas[i]-cost[i];
            if(cg<0){
                cg=0;
                t=i+1;
            }
        }
        return t;
    }
}