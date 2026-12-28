class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Record coverage intervals of existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Sweep left-to-right and greedily cover dark positions
        int addedBulbs = 0;
        int lit = 0;
        int i = 0;

        while (i < n) {
            lit += diff[i];
            if (lit > 0) {
                i++;
            } else {
                // Position i is dark; place a bulb at i + 1 to cover i, i+1, i+2
                addedBulbs++;
                
                // Advance prefix sum for the two skipped positions (i+1 and i+2)
                if (i + 1 < n) lit += diff[i + 1];
                if (i + 2 < n) lit += diff[i + 2];
                
                i += 3;
            }
        }

        return addedBulbs;
    }
}
