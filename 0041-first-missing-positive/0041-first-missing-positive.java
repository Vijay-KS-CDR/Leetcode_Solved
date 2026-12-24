class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int min = (int)1e5;
        int max = 0;
        for(int i:nums){
            set.add(i);
        }
        for(int i=1;i<(int)1e9;i++){
            if(!set.contains(i)){
                return i;
            }
        }
        return -1;
    }
}