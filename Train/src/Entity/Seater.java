package Entity;

public class Seater extends Coach{

    public Seater(Integer waitListCount,Integer seatCount) {
        super("SEATER",seatCount,waitListCount);
    }

    @Override
    public float getFareMultiplier() {
        return 1.0f;
    }
}
