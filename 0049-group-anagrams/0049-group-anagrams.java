class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<String>> map = new HashMap<>();
        for(String s:strs){
            char a[]=s.toCharArray();
            String org = s;
            Arrays.sort(a);
            String sotd = String.valueOf(a);
            map.putIfAbsent(sotd,new ArrayList<>());
            ArrayList<String> lst = map.get(sotd);
            lst.add(org);
            map.put(sotd,lst);
        }
        return new ArrayList<>(map.values());
    }
}