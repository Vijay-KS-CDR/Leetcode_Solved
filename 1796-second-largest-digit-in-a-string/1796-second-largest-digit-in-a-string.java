class Solution {
    public int secondHighest(String s) {
        int first = -1;
        for(int i=9;i>=0;i--){
            if(first == -1 && s.contains(String.valueOf(i))){
                first = i;
            }
            else if(first != i && s.contains(String.valueOf(i))){
                return i;
            }
        }
        return -1;
    }
}