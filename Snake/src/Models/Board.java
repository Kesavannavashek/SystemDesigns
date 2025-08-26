package Models;

import java.util.Random;

public class Board {

    char[][] board;
    private Snake snake;
    private int n;
    Random random;
    Food food;

    public Board(Snake snake, int n) {
        this.snake = snake;
        this.n = n;
        this.board = new char[n][n];
        this.random = new Random();
        this.food = new Food();
    }

    public void generateFood() {
        int row = -1;
        int col = -1;
        while (row < 0 ||(isSnake(row, col) || isSnakeHead(row,col))){
            row = random.nextInt(0, n );
            col = random.nextInt(0, n);
        }
        System.out.println(row+"->"+col);
        food.setFood(row, col);
    }

    public boolean isWall(int row, int col) {
        return row < 0 || col <0 || row == n  || col == n;
    }

    public boolean isFood(int row, int col) {
        return food.row == row && food.col == col;
    }

    public boolean isSnakeHead(int row, int col) {
        return snake.isHead(row, col);
    }

    public boolean isSnake(int row, int col) {
        return snake.isSnake(row, col);
    }

    public void printBoard() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isSnakeHead(i, j)) System.out.print(" @");
                else if (isFood(i, j)) System.out.print(" X");
                else if (isSnake(i, j)) System.out.print(" *");
                else System.out.print(" -");
            }
            System.out.println();
        }
    }

    public void moveSnake(int row, int col){
        boolean hasEaten = isFood(row,col);
        if(snake.isFirstBody(row,col)){
            System.out.println("Can't Move Backwards...");
            return;
        }
        snake.moveSnake(row,col,hasEaten);
        if (hasEaten){
            generateFood();
        }
    }

    public boolean isGameOver(){
        int[] snakeHead = snake.getHead();
        boolean isSnake = isSnake(snakeHead[0],snakeHead[1]);
        return isSnake || isWall(snakeHead[0],snakeHead[1]);
    }


    public void processCommand(char choice) {
        int[] snakeHead = snake.getHead();
        int row = snakeHead[0];
        int col = snakeHead[1];
        switch (choice){
            case 'u':
                row -= 1;

                break;
            case 'd' :
                row += 1;

                break;

            case 'l':
                col -= 1;
                break;

            case 'r':
                col += 1;
                break;

            default:
                System.out.println("Invalid Option");
                return;
        }
        moveSnake(row,col);
    }
}

