class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> hm = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (hm.containsKey(c))
                hm.put(c, hm.get(c) + 1);
            
            else hm.put(c, 1);
        }

        if (hm.size() == k)
            return 0;
        
        int count = 0;

        while (hm.size() > k) {
            char minKey = ' ';
            int minSize = Integer.MAX_VALUE;

            for (Map.Entry<Character, Integer> e : hm.entrySet()) 
                if (minSize > e.getValue()) {
                    minKey = e.getKey();
                    minSize = e.getValue();
                }
            
            count += minSize;
            hm.remove(minKey);
        }

        return count;
    }
}