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
        Queue<Integer> q = new PriorityQueue<>();
        for(int i:map.values()){
            q.add(i);
        }
        int rem = map.size()-k;
        while(rem-->0){
            deletions += q.poll();
        }
        return deletions;
    }
}