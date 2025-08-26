package Entity;

public class Booking {

    private Integer bookingId;
    private Integer taxiId;
    private Integer pickUpTime;
    private Integer dropTime;
    private Character pickUp;
    private Character destination;
    private Integer fare;
    private Integer totalKm;

    public Booking(Integer bookingId, Integer taxiId, Integer pickUpTime, Integer dropTime, Character pickUp, Character destination, Integer fare, Integer totalKm) {
        this.bookingId = bookingId;
        this.taxiId = taxiId;
        this.pickUpTime = pickUpTime;
        this.dropTime = dropTime;
        this.pickUp = pickUp;
        this.destination = destination;
        this.fare = fare;
        this.totalKm = totalKm;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }



    public Integer getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(Integer taxiId) {
        this.taxiId = taxiId;
    }

    public Integer getPickUpTime() {
        return pickUpTime;
    }

    public void setPickUpTime(Integer pickUpTime) {
        this.pickUpTime = pickUpTime;
    }

    public Integer getDropTime() {
        return dropTime;
    }

    public void setDropTime(Integer dropTime) {
        this.dropTime = dropTime;
    }

    public Character getPickUp() {
        return pickUp;
    }

    public void setPickUp(Character pickUp) {
        this.pickUp = pickUp;
    }

    public Character getDestination() {
        return destination;
    }

    public void setDestination(Character destination) {
        this.destination = destination;
    }

    public Integer getFare() {
        return fare;
    }

    public void setFare(Integer fare) {
        this.fare = fare;
    }

    public Integer getTotalKm() {
        return totalKm;
    }

    public void setTotalKm(Integer totalKm) {
        this.totalKm = totalKm;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", taxiId=" + taxiId +
                ", pickUpTime=" + pickUpTime +
                ", dropTime=" + dropTime +
                ", pickUp=" + pickUp +
                ", destination=" + destination +
                ", fare=" + fare +
                ", totalKm=" + totalKm +
                '}';
    }
}
