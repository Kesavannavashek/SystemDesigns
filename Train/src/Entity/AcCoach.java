package Entity;

public class AcCoach extends Coach{

    public AcCoach(Integer waitListCount,Integer seatCount) {
        super("AC",seatCount,waitListCount);
    }

    @Override
    public float getFareMultiplier() {
        return 2f;
    }
}
