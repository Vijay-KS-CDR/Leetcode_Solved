class Solution {
    private int reverse(int i){
        int sum = 0;
        while(i!=0){
            sum = sum * 10 + i%10;
            i=i/10;
        }
        return sum;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        for(int i:set){
            if(!set.contains(reverse(i))){
                return i;
            }
        }
        return -1;
    }
}