class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        char prev = '\0';
        for(char ch : s.toCharArray()){
            if(Character.isLetter(ch)){
                sb.append(ch);
                prev = ch;
                continue;
            }
            if(Character.isDigit(ch)){
                int val = ch - '0';
                char shifter= (char)(prev + val);
                sb.append(shifter);
            }
        }
        return sb.toString();
    }
}