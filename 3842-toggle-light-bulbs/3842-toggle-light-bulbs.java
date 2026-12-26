class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] status = new int[100];

        for (int i = 0; i < 100; i++)
            status[i] = 0;
        
        int n = bulbs.size();

        for (int i = 0; i < n; i++) {
            int bulb = bulbs.get(i) - 1;

            if (status[bulb] == 0)
                status[bulb] = 1;
            
            else status[bulb] = 0;
        }

        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < 100; i++)
            if (status[i] == 1)
                res.add(i + 1);
        
        return res;
    }
}