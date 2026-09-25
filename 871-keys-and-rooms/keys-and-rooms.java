class Solution {
    private void dfs(int room, List<List<Integer>> rooms, boolean[] visited) {
        visited[room] = true;

        for (int key : rooms.get(room)) {
            if (!visited[key]) {
                dfs(key, rooms, visited);
            }
        }
    }

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        boolean[] visited = new boolean[rooms.size()];

        // Start from room 0
        dfs(0, rooms, visited);

        // Check if every room was visited
        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }

        return true;
    }
}