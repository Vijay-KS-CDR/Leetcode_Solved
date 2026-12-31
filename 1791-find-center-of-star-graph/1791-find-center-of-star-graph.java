class Solution {
    public int findCenter(int[][] edges) {
      HashMap<Integer,Integer> map = new HashMap<>();
      for(int i[]:edges){
            for(int j:i){
                map.put(j,map.getOrDefault(j,0)+1);
            }
      }
      int max = 0;
      int ans = 0;
      for(int i:map.keySet()){
        if(map.get(i)>max){
            max = map.get(i);
            ans = i;
        }
      }
      return ans;
    }
}