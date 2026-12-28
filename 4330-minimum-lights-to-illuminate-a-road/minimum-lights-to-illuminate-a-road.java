class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;

        int[] diff = new int[n + 1];

        // 1. Mark ranges covered by existing working bulbs using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Build the visibility array via prefix sum
        boolean[] visible = new boolean[n];
        int curr = 0;
        for (int i = 0; i < n; i++) {
            curr += diff[i];
            if (curr > 0) {
                visible[i] = true;
            }
        }

        // 3. Greedily place new bulbs at the first unlit spot i (placed at i + 1, covers i, i+1, i+2)
        int added = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                added++;
                i += 3;
            }
        }

        return added;
    }
}