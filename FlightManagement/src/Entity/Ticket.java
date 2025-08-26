package Entity;


import java.time.LocalDateTime;

public class Ticket {
    private Integer ticketId;
    private Integer userId;
    private String flightName;
    private String classType;
    private Integer fare;
    private LocalDateTime bookedAt;
    private boolean isMealOpted;
    private String mealOpted;

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public Ticket(Integer ticketId, Integer userId, String flightName, String classType, Integer fare, LocalDateTime  bookedAt, String isMealOpted) {
        this.userId = userId;
        this.ticketId = ticketId;
        this.flightName = flightName;
        this.classType = classType;
        this.fare = fare;
        this.bookedAt = bookedAt;
        this.mealOpted = isMealOpted;
    }

    public boolean isMealOpted() {
        return isMealOpted;
    }

    public void setMealOpted(boolean mealOpted) {
        isMealOpted = mealOpted;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFlightName() {
        return flightName;
    }

    public void setFlightName(String flightName) {
        this.flightName = flightName;
    }

    public String getClassType() {
        return classType;
    }

    public void setClassType(String classType) {
        this.classType = classType;
    }

    public Integer getFare() {
        return fare;
    }

    public void setFare(Integer fare) {
        this.fare = fare;
    }

    public LocalDateTime  getBookedAt() {
        return bookedAt;
    }

    public void setBookedAt(LocalDateTime  bookedAt) {
        this.bookedAt = bookedAt;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", userId=" + userId +
                ", flightName='" + flightName + '\'' +
                ", classType='" + classType + '\'' +
                ", fare=" + fare +
                ", bookedAt=" + bookedAt +
                ", mealOpted='" + mealOpted + '\'' +
                '}';
    }
}
