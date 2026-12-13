class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        char ch = ' ';

        for (int i = 0; i < sb.length(); i++) {
            if (i % 2 == 0) 
                ch = sb.charAt(i);
            
            else {
                int shift = sb.charAt(i) - '0';
                sb.setCharAt(i, (char)(ch + shift));
            }
        }

        return sb.toString();
    }
}