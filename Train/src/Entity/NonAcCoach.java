package Entity;

public class NonAcCoach extends Coach{

    public NonAcCoach(Integer waitListCount,Integer seatCount) {
        super("NONAC",seatCount,waitListCount);
    }

    @Override
    public float getFareMultiplier() {
        return 1.5f;
    }
}
