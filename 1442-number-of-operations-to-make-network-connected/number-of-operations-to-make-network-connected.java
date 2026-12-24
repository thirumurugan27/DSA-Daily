
class Solution {
    public int findParent(int node, int[] parent) {
        if(node == parent[node]) return node;

        return parent[node] = findParent(parent[node], parent);
    }

    public void union(int u, int v, int[] parent, int[] rank) {
        int pu = findParent(u, parent);
        int pv = findParent(v, parent);

        if(pu == pv) return;

        if(rank[pu] < rank[pv]) {
            parent[pu] = pv;
        }
        else if(rank[pv] < rank[pu]) {
            parent[pv] = pu;
        }
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    public int makeConnected(int n, int[][] connections) {

        if(connections.length < n-1) return -1;

        int[] parent = new int[n];
        int[] rank = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int components = n;

        for(int[] edge : connections) {
            int u = edge[0];
            int v = edge[1];

            int pu = findParent(u, parent);
            int pv = findParent(v, parent);

            if(pu != pv) {
                union(pu, pv, parent, rank);
                components--;
            }
        }

        return components - 1;
    }
}
