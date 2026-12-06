class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> netOutDegree = new HashMap<>();

        // 1. Build directed graph and track (outDegree - inDegree)
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            netOutDegree.put(u, netOutDegree.getOrDefault(u, 0) + 1);
            netOutDegree.put(v, netOutDegree.getOrDefault(v, 0) - 1);
        }

        // 2. Pick start node: vertex with outDegree - inDegree == 1, or any vertex with outgoing edges
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netOutDegree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Iterative post-order DFS to prevent StackOverflowError when E = 10^5
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollFirst());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reverse post-order vertex list and build consecutive pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}