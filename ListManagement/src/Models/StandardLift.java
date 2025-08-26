package Models;

import java.util.HashSet;

public class StandardLift extends Lift{

    public StandardLift(int id, int capacity, int currentFloor, boolean isMoveUp, HashSet<Integer> set) {
        super(id, capacity, currentFloor, isMoveUp, set);
    }

    @Override
    public void moveToFloor(int targetFloor) {
        System.out.println("Moving...");
        this.setCurrentFloor(targetFloor);
    }

    @Override
    public int getNumberOfStops(int source, int target) {
        int min = Math.min(source,target);
        int max = Math.max(source,target);
        int count = max - min;
        for(int i=min+1;i<=max;i++){
            if(isRestricted(i)) count--;
        }
        return count;
    }


    @Override
    public boolean isRestricted(int floor) {
        HashSet<Integer> set = this.getSet();
        return set.contains(floor);
    }


}
