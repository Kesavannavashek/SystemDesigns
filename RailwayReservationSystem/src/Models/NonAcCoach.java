package Models;

import java.util.HashMap;

public class NonAcCoach extends Coach{
    public NonAcCoach(Integer waitListCount, HashMap<Integer, Boolean> seats, String coachType) {
        super(waitListCount, seats, coachType);
    }

    @Override
    public Float getFareMultiplier() {
        return 1.5f;
    }
}
