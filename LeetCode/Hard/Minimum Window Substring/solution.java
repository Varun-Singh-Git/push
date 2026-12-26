class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        // Frequency array for ASCII characters needed from t
        int[] targetFreq = new int[128];
        for (char c : t.toCharArray()) {
            targetFreq[c]++;
        }

        int left = 0, right = 0;
        int required = t.length(); // Total characters still needed
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        while (right < s.length()) {
            char rightChar = s.charAt(right);

            // If rightChar is still needed, decrement the required count
            if (targetFreq[rightChar] > 0) {
                required--;
            }
            // Decrement frequency (extra characters will become negative)
            targetFreq[rightChar]--;
            right++;

            // When all characters are matched, try shrinking the window from the left
            while (required == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    minStart = left;
                }

                char leftChar = s.charAt(left);
                targetFreq[leftChar]++;

                // If frequency becomes > 0, we just removed a necessary character
                if (targetFreq[leftChar] > 0) {
                    required++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}
