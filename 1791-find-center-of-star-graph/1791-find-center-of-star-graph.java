class Solution {
    public int findCenter(int[][] edges) {
        int x1 = edges[0][0], y1 = edges[0][1];
        int x2 = edges[1][0], y2 = edges[1][1];
        return (x1 == x2 || x1 == y2) ? x1 : y1;
    }
}