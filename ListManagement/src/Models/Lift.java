package Models;

import java.util.HashSet;

public abstract class Lift {
    private int id;
    private int capacity;
    private int currentFloor;
    private boolean isMoveUp;
    HashSet<Integer> set;

    public Lift(int id, int capacity, int currentFloor, boolean isMoveUp,HashSet<Integer> set) {
        this.id = id;
        this.capacity = capacity;
        this.currentFloor = currentFloor;
        this.isMoveUp = isMoveUp;
        this.set = set;
    }

    public abstract void moveToFloor(int targetFloor);

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public boolean isMoveUp() {
        return isMoveUp;
    }

    public void setMoveUp(boolean moveUp) {
        isMoveUp = moveUp;
    }

    public HashSet<Integer> getSet() {
        return set;
    }

    public abstract int getNumberOfStops(int source,int target);

    public abstract boolean isRestricted(int floor);
}
