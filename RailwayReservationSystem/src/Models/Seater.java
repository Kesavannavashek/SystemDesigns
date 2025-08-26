package Models;

import java.util.HashMap;

public class Seater extends Coach{
    public Seater(Integer waitListCount, HashMap<Integer, Boolean> seats, String coachType) {
        super(waitListCount, seats, coachType);
    }

    @Override
    public Float getFareMultiplier() {
        return 1.0f;
    }
}
