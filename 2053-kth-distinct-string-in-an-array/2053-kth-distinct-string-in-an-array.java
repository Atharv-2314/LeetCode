class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count = 0;
        HashMap<String, Integer> freqMap = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (freqMap.containsKey(arr[i]))
                freqMap.put(arr[i], freqMap.get(arr[i]) + 1);

            else freqMap.put(arr[i], 1);
        }

        for (int i = 0; i < arr.length; i++) 
            if (freqMap.get(arr[i]) == 1) {
                count++;

                if (count == k)
                    return arr[i];
            }

        return "";
    }
}