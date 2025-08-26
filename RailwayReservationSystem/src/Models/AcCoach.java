package Models;

import java.util.HashMap;

public class AcCoach extends Coach{

    public AcCoach(Integer waitListCount, HashMap<Integer, Boolean> seats, String coachType) {
        super(waitListCount, seats, coachType);
    }

    @Override
    public Float getFareMultiplier() {
        return 2.0f;
    }
}
