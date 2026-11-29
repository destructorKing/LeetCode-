class Solution {

    int[] parent;
    int[] size;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        a = find(a);
        b = find(b);

        if (a == b) return;

        if (size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        size[a] += size[b];
    }

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            // Already in the same component
            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = find(r[0]);
                int y = find(r[1]);

                if ((x == u && y == v) ||
                    (x == v && y == u)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
