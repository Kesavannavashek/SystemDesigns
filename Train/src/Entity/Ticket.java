package Entity;

public class Ticket {
    private Integer TicketNo;
    private String coachType;
    private Integer seatNumber;
    private String TicketStatus;

    public Ticket(Integer ticketNo, String coachType, Integer seatNumber, String ticketStatus) {
        TicketNo = ticketNo;
        this.coachType = coachType;
        this.seatNumber = seatNumber;
        TicketStatus = ticketStatus;
    }

    public Integer getTicketNo() {
        return TicketNo;
    }

    public void setTicketNo(Integer ticketNo) {
        TicketNo = ticketNo;
    }

    public String getCoachType() {
        return coachType;
    }

    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getTicketStatus() {
        return TicketStatus;
    }

    public void setTicketStatus(String ticketStatus) {
        TicketStatus = ticketStatus;
    }
}
