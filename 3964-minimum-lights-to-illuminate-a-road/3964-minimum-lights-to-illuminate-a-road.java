class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Calculate coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0;
        int coverage = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            // Already covered by an existing or additional bulb
            if (coverage > 0 || i <= extraRight) {
                continue;
            }

            // Place additional bulb at i + 1
            int pos = Math.min(n - 1, i + 1);

            ans++;

            // New bulb covers [pos-1, pos+1]
            extraRight = Math.min(n - 1, pos + 1);
        }

        return ans;
    }
}