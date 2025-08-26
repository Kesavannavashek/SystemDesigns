package Service;

import Entity.Flight;
import Entity.Ticket;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Objects;

public class BookingManager {

    FlightManager flightManager;
    ArrayList<Ticket> tickets;

    public BookingManager() {
        this.flightManager =  new FlightManager();
        this.tickets =  new ArrayList<>();
    }

    public Ticket bookTicket(String flightName, Integer customerId, char classType, boolean isMealOpted) {
        Flight flight = flightManager.flightSelector.get(flightName);
        if (flight == null) {
            System.out.println("Flight Name is wrong!");
            return null;
        }

        boolean isBusiness = Objects.equals(classType, 'B');
        int seatCounter = isBusiness ? flight.getBusinessCounter() : flight.getEconomyCounter();
        int seatLimit = isBusiness ? flight.getBusinessSeatCount() : flight.getEconomySeatCount();

        if (seatCounter >= seatLimit) {
            System.out.printf("No seats available for %s class!\n", isBusiness ? "Business" : "Economy");
            return null;
        }

        int fare = isBusiness ? flight.getBusinessPrice() : flight.getEconomyPrice();
        if (isMealOpted) fare += flight.getFoodPrice();

        LocalDateTime bookedAt = LocalDateTime.now();
        String mealStatus = isMealOpted ? "YES" : "NO";
        String classLabel = isBusiness ? "Business" : "Economy";

        if (isBusiness) flight.increaseBusinessBookingCounter();
        else flight.increaseEconomyBookingCounter();
        int counter = isBusiness ? flight.getBusinessCounter() : flight.getEconomyCounter();
       Ticket ticket = new Ticket(counter,customerId, flightName, classLabel, fare, bookedAt, mealStatus);
       tickets.add(ticket);
       return ticket;
    }

    public LinkedList<Ticket> showAllTicketForCustomer(Integer customerId, String flightName){
        LinkedList<Ticket> list = new LinkedList<>();
        for(Ticket ticket : tickets){
            if(ticket.getFlightName().equals(flightName) && ticket.getUserId().equals(customerId))list.add(ticket);
        }
        if(list.isEmpty()){
            return null;
        }
        return list;
    }

    public void cancelTicket(LinkedList<Ticket> list,int index){
        if(index <= 0 || index > list.size()){
            System.out.println("invalid Index!");
            return;
        }
        Ticket ticketToRemove = list.get(index-1);
        tickets.remove(ticketToRemove);
        System.out.println("Ticket Cancelled, You will get the refund of Rs."+ticketToRemove.getFare()+" in 24 hours !");
        Flight flight = flightManager.flightSelector.get(ticketToRemove.getFlightName());
        if (ticketToRemove.getClassType().equals("Business")) {
            flight.decreaseBusinessBookingCounter();
        } else {
            flight.decreaseEconomyBookingCounter();
        }
    }


}
