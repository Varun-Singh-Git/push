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

        int addedBulbs = 0;
        int activeLights = 0;
        int i = 0;

        // 2. Greedily cover unlit positions
        while (i < n) {
            activeLights += diff[i];

            if (activeLights > 0) {
                // Position i is already illuminated
                i++;
            } else {
                // Position i is dark: place a bulb at (i + 1) to cover [i, i + 1, i + 2]
                addedBulbs++;

                // Advance by 3 positions while keeping the running difference sum accurate
                if (i + 1 < n) activeLights += diff[i + 1];
                if (i + 2 < n) activeLights += diff[i + 2];
                i += 3;
            }
        }

        return addedBulbs;
    }
}
