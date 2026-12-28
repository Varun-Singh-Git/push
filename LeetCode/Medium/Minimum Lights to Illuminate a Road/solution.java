class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // Pass 1 (Left-to-Right): Mark positions illuminated from the left
        int rightReach = -1;
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int reach = i + lights[i];
                if (reach > rightReach) {
                    rightReach = reach;
                }
            }
            if (rightReach >= i && lights[i] == 0) {
                lights[i] = -1; // Mark as covered without overwriting original bulb values (> 0)
            }
        }

        // Pass 2 (Right-to-Left): Mark positions illuminated from the right
        int leftReach = n;
        for (int i = n - 1; i >= 0; i--) {
            if (lights[i] > 0) {
                int reach = i - lights[i];
                if (reach < leftReach) {
                    leftReach = reach;
                }
            }
            if (leftReach <= i && lights[i] == 0) {
                lights[i] = -1;
            }
        }

        // Pass 3 (Greedy Sweep): Place a bulb at (i + 1) whenever position i is still 0
        int added = 0;
        int i = 0;
        while (i < n) {
            if (lights[i] != 0) {
                i++;
            } else {
                added++;
                i += 3;
            }
        }

        return added;
    }
}
