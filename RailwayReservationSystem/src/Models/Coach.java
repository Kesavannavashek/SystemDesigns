package Models;

import java.util.HashMap;

public abstract class Coach {
    private Integer waitListCount;
    private HashMap<Integer,Boolean> seats;
    private String coachType;


    public Coach(Integer waitListCount, HashMap<Integer, Boolean> seats, String coachType) {
        this.waitListCount = waitListCount;
        this.seats = seats;
        this.coachType = coachType;
    }

    public abstract Float getFareMultiplier();
}
