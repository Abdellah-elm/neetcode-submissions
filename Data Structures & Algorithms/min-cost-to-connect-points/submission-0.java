class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;

        boolean[] t = new boolean[n];
        int[] mindis = new int[n];
        Arrays.fill(mindis, Integer.MAX_VALUE);  
        mindis[0] = 0;
        int tt = 0;                              

        for (int s = 0; s < n; s++) {

            int u = -1;                         
            for (int i = 0; i < n; i++) {
                if (!t[i] && (u == -1 || mindis[i] < mindis[u])) {
                    u = i;
                }
            }

            t[u] = true;
            tt += mindis[u];

            for (int o = 0; o < n; o++) {
                if (!t[o]) {
                    int dist = Math.abs(points[u][0] - points[o][0])
                             + Math.abs(points[u][1] - points[o][1]);
                    if (dist < mindis[o]) {       
                        mindis[o] = dist;
                    }
                }
            }
        }                                         

        return tt;                               
    }
}