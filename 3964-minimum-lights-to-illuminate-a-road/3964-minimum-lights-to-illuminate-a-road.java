
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0)
                continue;

            int low = Math.max(0, i - lights[i]);
            int high = Math.min(n - 1, i + lights[i]);

            diff[low]++;
            diff[high + 1]--;
        }

        int active = 0, unlit = 0, res = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0)
                unlit++;

            else {
                res += (unlit + 2) / 3;
                unlit = 0;
            }
        }

        res += (unlit + 2) / 3;
        return res;
    }
}