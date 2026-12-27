class Solution {
    public int maxLevel(int x, int fastrate, int slowrate, int t) {
        while(x<70){
            if(t>=fastrate){
                x++;
                t=t-fastrate;
            }else{
                break;
            }
        }
        while(t>0){
            if(t>=slowrate){
                x++;
                t=t-slowrate;
            }else{
                break;
            }
        }
        return x>100?100:x;
    }
}