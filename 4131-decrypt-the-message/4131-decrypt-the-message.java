class Solution {
    public String decryptMessage(String s) {
        StringBuilder temp = new StringBuilder();
        for(String a:s.split("\\s+")){
            String arr[]=a.split("#");
            int minus = Integer.parseInt(arr[1])%26;
            for(char ch:arr[0].toCharArray()){
               int diff = ch - 'a' - minus;
               if(diff<0){
                 diff = 26+diff; 
               }
               temp.append((char)(diff+97));
            }
            temp.append(" ");
        }
        temp.deleteCharAt(temp.length()-1);
        return temp.toString();
    }
}