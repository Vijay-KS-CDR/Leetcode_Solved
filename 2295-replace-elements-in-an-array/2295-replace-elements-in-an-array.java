class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i[]:operations){
            int a = i[0];
            int b = i[1];
            int cur = map.get(a);
            nums[cur] = b;
            map.remove(a);
            map.put(b,cur);
        }
        return nums;
    }
}