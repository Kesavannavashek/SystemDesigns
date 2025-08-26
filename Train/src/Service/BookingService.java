package Service;

import Entity.Coach;
import Entity.Ticket;

import java.util.ArrayList;
import java.util.Map;

public class BookingService {
    private Integer ticketNumber = 0;
    private Map<String, Coach> coaches;
    ArrayList<Ticket> tickets ;
    public BookingService(Map<String, Coach> coaches) {
        this.coaches = coaches;
        tickets = new ArrayList<>();
    }

    public Ticket bookTicket(String coachType) {
        Coach coach = getCoachType(coachType);
        Ticket ticket = null;
        if (coach == null) {
            System.out.println("Invalid coach type.");
            return null;
        }

        if (coach.hasAvailableSeat()) {
            coach.incrementBookedSeats();
            ticket = new Ticket(++ticketNumber, coach.getCoachType(), coach.getBookedSeats(), "CONFIRMED");
            tickets.add(ticket);
            return ticket;
        } else {
            return null;
        }
    }


    public Ticket bookWaitList(String coachType) {
        Ticket ticket =  null;
        Coach coach = getCoachType(coachType);
        if (coach == null) return null;

        if (coach.hasWaitlistRoom()) {
            coach.incrementWaitlisted();
            ticket = new Ticket(++ticketNumber, coach.getCoachType(), -1, "WAITLIST");
            tickets.add(ticket);
        } else {
            System.out.println("Waitlist full in coach: " + coachType);
            return null;
        }
        return ticket;
    }

    private Coach getCoachType(String coachType) {
        return coaches.get(coachType.toUpperCase());
    }

    public boolean cancelTicket(int ticketNumber) {

        for (Ticket ticket : tickets){
            if(ticket.getTicketNo().equals(ticketNumber)){
                String coachName = ticket.getCoachType();
                Coach coach = getCoachType(coachName);
                coach.decrementBookedSeats();

                 tickets.remove(ticket);
                 return true;
            }
        }
        return false;
    }

    public void showStatus() {
        System.out.println("-------- Train Coach Status --------");
        for (Coach coach : coaches.values()) {
            System.out.println("Coach Type: " + coach.getCoachType());
            System.out.println("Booked Seats: " + coach.getBookedSeats() + "/" + coach.getMaxSeats());
            System.out.println("Waitlist Count: " + coach.getWaitlisted() + "/" + coach.getMaxWaitlist());
            System.out.println("-----------------------------------");
        }
    }
}
