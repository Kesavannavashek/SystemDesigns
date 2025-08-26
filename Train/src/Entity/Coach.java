package Entity;

public abstract class Coach {
    protected String coachType;
    protected int bookedSeats = 0;
    protected int waitlisted = 0;
    protected int maxSeats;
    protected int maxWaitlist;

    public Coach(String coachType, int maxSeats, int maxWaitlist) {
        this.coachType = coachType;
        this.maxSeats = maxSeats;
        this.maxWaitlist = maxWaitlist;
    }

    public String getCoachType() { return coachType; }

    public int getBookedSeats() { return bookedSeats; }
    public void incrementBookedSeats() { this.bookedSeats++; }
    public void decrementBookedSeats() { this.bookedSeats--; }
    public void decrementWaitlisted() { this.bookedSeats--; }

    public int getWaitlisted() { return waitlisted; }
    public void incrementWaitlisted() { this.waitlisted++; }

    public int getMaxSeats() { return maxSeats; }
    public int getMaxWaitlist() { return maxWaitlist; }

    public boolean hasAvailableSeat() {
        return bookedSeats < maxSeats;
    }

    public boolean hasWaitlistRoom() {
        return waitlisted < maxWaitlist;
    }

    public abstract float getFareMultiplier();
}

