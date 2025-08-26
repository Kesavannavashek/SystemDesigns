package Service;

import Models.Lift;

import java.util.List;

public class LiftManagement {
    List<Lift> lifts;

    public LiftManagement(List<Lift> lifts) {
        this.lifts = lifts;
    }

    public void showLiftDetails(){
        for (Lift lift : lifts){
            System.out.println("Lift "+lift.getId() +" : "+ lift.getCurrentFloor());
        }
    }

    public Lift getBestLift(int source,int target,char userDirection){
        int min = Integer.MAX_VALUE;
        int minStops = Integer.MAX_VALUE;
        Lift assignedLift = null;
        for(Lift lift : lifts){
            if(lift.isRestricted(target)) continue;
            int liftCurrent = lift.getCurrentFloor();
            int minStop = getDistance(liftCurrent,source) + lift.getNumberOfStops(source,target);
            int distance = getDistance(liftCurrent,source);
            if(min > distance && minStop < minStops){
                min = distance;
                assignedLift = lift;
                minStops = minStop;
            }
            else if(min == distance){
                if(userDirection == 'D' && liftCurrent >= target ){
                   assignedLift = lift;
                } else if (userDirection == 'U' && liftCurrent <= target) {
                    assignedLift = lift;
                }
            }

        }
        return assignedLift;
    }

    public void move(int source,int target){
        char direction  = source > target ? 'D': 'U';
        Lift closestLift = getBestLift(source,target,direction);
        moveLift(closestLift,source);
        moveLift(closestLift,target);
    }

    public void moveLift(Lift lift ,int target){
        lift.moveToFloor(target);
        System.out.println("Lift "+lift.getId()+" arrived to "+target+" floor..!");
    }

    public int getDistance(int currentFloor,int targetFloor){
        return Math.abs(currentFloor-targetFloor);
    }
}
