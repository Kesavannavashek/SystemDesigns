package Models;

import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;

public class Snake {
    private int[] head;
    private Deque<int[]> body;
    private HashSet<String> bodySet;

    public Snake(int row, int col) {
        this.head = new int[]{row, col};
        this.body = new LinkedList<>();
        this.bodySet = new HashSet<>();
    }

    public int[] getHead() {
        return head;
    }

    public void setHead(int[] head) {
        this.head = head;
    }

    public Deque<int[]> getBody() {
        return body;
    }

    public void setBody(Deque<int[]> body) {
        this.body = body;
    }

    public HashSet<String> getBodySet() {
        return bodySet;
    }

    public void setBodySet(HashSet<String> bodySet) {
        this.bodySet = bodySet;
    }

    public boolean isSnake(int row, int col) {
        return bodySet.contains(row + "," + col);
    }

    public void moveSnake(int row, int col, boolean hasEaten) {
        body.addFirst(head);
        bodySet.add(head[0] + "," + head[1]);
        this.setHead(new int[]{row, col});
        if (!hasEaten) {
            int[] tail = body.removeLast();
            bodySet.remove(tail[0] + "," + tail[1]);
        }
    }

    public boolean isFirstBody(int row, int col) {
        int[] neck = body.peek();
        if (neck == null) return false;
        return neck[0] == row && neck[1] == col;

    }

    public boolean isHead(int row, int col) {
        return head[0] == row && head[1] == col;
    }
}
