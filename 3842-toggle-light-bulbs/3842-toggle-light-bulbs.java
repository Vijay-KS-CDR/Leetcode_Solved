class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int freq[]=new int[101];
        ArrayList<Integer> lst = new ArrayList<>();
        for(int i:bulbs){
            if(freq[i]>0){
                freq[i]--;
            }
            else{
                freq[i]++;
            }
        }
        for(int i=0;i<=100;i++){
            if(freq[i]>0){
                lst.add(i);
            }
        }
        return lst;
    }
}