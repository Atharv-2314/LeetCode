class Solution {
    public int secondHighest(String s) {
        int largest = -1, second = -1;
        HashSet<Character> hs = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!Character.isDigit(ch) || hs.contains(ch)) continue;

            hs.add(ch);
            int val = ch - '0';

            if (val > largest) {
                second = largest;
                largest = val;

            } 
            
            else if (val > second && val < largest) 
                second = val;
        }

        return second;
    }
}