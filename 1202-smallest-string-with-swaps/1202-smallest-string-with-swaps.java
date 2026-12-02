
class Solution {
    int[] parent;
    int[] rank;

    int find(int x) {
        if (x == parent[x]) return x;

        return parent[x] = find(parent[x]);
    }

    void unite(int x, int y) {
        int x_parent = find(x);
        int y_parent = find(y);

        if (x_parent == y_parent)
            return;

        if (rank[x_parent] < rank[y_parent]) {
            parent[x_parent] = y_parent;
        }
        else if (rank[y_parent] < rank[x_parent]) {
            parent[y_parent] = x_parent;
        }
        else {
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> p : pairs) {
            unite(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int head = find(i);
            mp.computeIfAbsent(head, key -> new ArrayList<>()).add(i);
        }

        char[] arr = s.toCharArray();

        for (Map.Entry<Integer, List<Integer>> entry : mp.entrySet()) {
            List<Integer> indices = entry.getValue();

            StringBuilder str = new StringBuilder();

            for (int idx : indices) {
                str.append(arr[idx]);
            }

            char[] chars = str.toString().toCharArray();
            Arrays.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                int idx = indices.get(i);
                arr[idx] = chars[i];
            }
        }

        return new String(arr);
    }
}