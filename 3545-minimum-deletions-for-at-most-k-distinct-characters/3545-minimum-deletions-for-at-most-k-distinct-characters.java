class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int deletions = 0;
        if(map.size()<=k){
            return 0;
        }
        List<Integer> lst = new ArrayList(map.values());
        Collections.sort(lst,Collections.reverseOrder());
        for(int i:lst){
            if(k<=0){
                deletions+=i;
            }else{
                k--;
            }
        }
        return deletions;
    }
}