class Solution {
    public int maxSatisfaction(int[] sat) {
        int max=0;
        Arrays.sort(sat);
        for(int i=0;i<sat.length;i++){
            int k = 1;
            int temp = 0;
            for(int j=i;j<sat.length;j++){
                temp+=k*sat[j];
                k++;
            }
            max=Math.max(temp,max);
        }
        return max;
    }
}