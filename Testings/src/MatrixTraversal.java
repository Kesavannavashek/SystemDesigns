import java.util.LinkedList;
import java.util.Queue;

public class MatrixTraversal {
    public static void main(String[] args) {
        char[][] maze = {{'+','+','+'},{'.','.','.'},{'+','+','+'}};
        int[] entrance = {1,0};
        System.out.println(nearestExit(maze,entrance));
    }

    static public int nearestExit(char[][] maze, int[] entrance) {
        boolean[][] vis =  new boolean[maze.length][maze[0].length];
        for(int i=0;i<maze.length;i++){
            for(int j=0;j<maze[0].length;j++){
                if(maze[i][j] != '.')vis[i][j] = true;
            }
        }
        int[] dRow = {-1,0,0,1};
        int[] dCol = {0,1,-1,0};
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(entrance);
        vis[entrance[0]][entrance[1]] = true;
        int steps=0;
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            int row = curr[0];
            int col = curr[1];
            if(row <=0 || row >= maze.length-1 || col <= 0 || col >= maze[0].length-1) {
                if (row != entrance[0] || col != entrance[1]) {
                    return steps;
                }
            }
            for (int i = 0; i < 4; i++) {
                int currRow = row+dRow[i];
                int currCol = col+dCol[i];
                if(currRow >=0 && currRow <= maze.length-1 && currCol >= 0 && currCol <= maze[0].length-1 && !vis[currRow][currCol])queue.offer(new int[]{currRow,currCol});
            }
            steps++;
        }
        return steps;
    }
}
