import java.util.LinkedList;
import java.util.Queue;

public class DungeonGame {
    public static void main(String[] args) {
        char[][] grid = {
                {'A', '.', '.', '#', 'T'},
                {'.', '#', '.', '.', '.'},
                {'.', '.', '.', '#', '.'},
                {'.', 'M', '.', '.', '.'},
                {'.', '.', '#', '.', '.'}
        };

        System.out.println(game(grid));

    }

    public static boolean game(char[][] grid){
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int adventurerRow = -1;
        int adventurerCol = -1;
        int monsterRow = -1;
        int monsterCol = -1;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                int ch = grid[i][j];
                if(ch == '#')visited[i][j] = true;
                if(ch == 'A'){
                    adventurerRow = i;
                    adventurerCol = j;
                } else if (ch == 'M') {
                    monsterRow=i;
                    monsterCol = j;
                }
            }
        }
        int adventurer = calculateMinPathBFS(visited,grid,adventurerRow,adventurerCol);
        int monster = calculateMinPathBFS(visited,grid,monsterRow,monsterCol);
        System.out.println(adventurer +" "+monster);
        return adventurer < monster;
    }

    private static int calculateMinPathBFS(boolean[][] visited, char[][] grid, int r, int c) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{r,c,0});
        visited[r][c] = true;
        int[][] dir = {{0,-1},{-1,0},{1,0},{0,1}};
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            int currR = curr[0],currC = curr[1],steps = curr[2];
            visited[currR][currC] = false;
            if (grid[currR][currC] == 'T')return steps;
            for (int[] direction : dir){
                int row = currR + direction[0];
                int  col = currC + direction[1];
                if(row >= 0 && row < grid.length && col >=0 && col < grid[0].length && !visited[row][col]){
                    queue.offer(new int[]{row,col,steps+1});
                    visited[row][col] = true;
                }
            }
        }
        return -1;
    }


    private static int calculateMinPath(boolean[][] visited, char[][] grid, int r, int c) {
        // Out of bounds or wall or already visited
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == '#' || visited[r][c]) {
            return Integer.MAX_VALUE;
        }

        // Reached treasure
        if (grid[r][c] == 'T') return 0;

        visited[r][c] = true;

        int top = calculateMinPath(visited, grid, r - 1, c);
        int bottom = calculateMinPath(visited, grid, r + 1, c);
        int left = calculateMinPath(visited, grid, r, c - 1);
        int right = calculateMinPath(visited, grid, r, c + 1);

        visited[r][c] = false;

        int min = Math.min(Math.min(top, bottom), Math.min(left, right));

        return (min == Integer.MAX_VALUE) ? Integer.MAX_VALUE : min + 1;
    }
}
