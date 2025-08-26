import java.util.LinkedList;
import java.util.Queue;

public class BFS {

    class Node {
        int row;
        int col;
        int dist;

        public Node(int row, int col, int dist) {
            this.row = row;
            this.col = col;
            this.dist = dist;
        }
    }


    public static void main(String[] args) {
        int[][] grid = {{3, 3, 1, 0},
                {3, 0, 3, 3},
                {2, 3, 0, 3},
                {0, 3, 3, 3}};

        BFS b = new BFS();
        System.out.println(b.findSteps(grid));
    }

    int findSteps(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        Node source = null;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
//                System.out.println(i + "->" + j);
                if (grid[i][j] == 1) {
                    source = new Node(i, j, 0);
                    vis[i][j] = true;
                    break;
                }
            }
            if (source != null) break;
        }

        if (source == null) return -1;
        Queue<Node> q = new LinkedList<>();
        q.add(source);
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};
        while (!q.isEmpty()) {
            Node curr = q.poll();
            int row = curr.row;
            int col = curr.col;
            int dist = curr.dist;
            if (grid[row][col] == 2) return dist;
            for (int i = 0; i < 4; i++) {
                int nr = row + dx[i];
                int nc = col + dy[i];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && !vis[nr][nc] && grid[nr][nc] != 0) {
                    vis[nr][nc] = true;
                    q.add(new Node(nr, nc, dist + 1));
                }
            }
        }
        return -1;
    }
}
