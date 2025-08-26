import Entity.*;
import Service.BookingService;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Coach> coaches = new HashMap<>();
        coaches.put("AC",new AcCoach(10,60));
        coaches.put("NONAC",new NonAcCoach(10,60));
        coaches.put("SEATER",new Seater(10,60));
        BookingService bookingService = new BookingService(coaches);
        System.out.println("|----------** WELCOME TO RESERVATION SYSTEM **----------|");
        while(true){
            System.out.println("Enter any below option : \n1.BookTicket\n2.Cancel Ticket\n3.View Available seats");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Your Preferred Coach (AC,NonAC,SEATER) : ");
                    String coachType = sc.next();
                    Ticket ticket = bookingService.bookTicket(coachType);
                    System.out.println("Booking ticket...");
                    if(ticket == null){
                        System.out.println("No tickets available...");
                        System.out.println("Would you like to book in waiting list, if available? (Y/N) :");
                        char op = sc.next().toUpperCase().charAt(0);
                        if(op == 'Y'){
                            ticket = bookingService.bookWaitList(coachType);
                            if(ticket != null){
                                System.out.println("Booked Successfully :)");
                                System.out.println("Here is your Ticket Number : "+ticket.getTicketNo());
                            }else System.out.println("Waiting List full!...");
                        }
                        else {
                            System.out.println("Thanks For Using Reservation System..");
                        }
                    }else {
                        System.out.println("Ticket booked Successfully!!!");
                        System.out.println("Your Ticket Number is : "+ticket.getTicketNo());
                    }

                    break;
                case 2:
                    System.out.println("Enter the ticket number would you like to cancel :");
                    int ticketNumber = sc.nextInt();
                    System.out.println("Cancelling ticket...");
                    boolean status = bookingService.cancelTicket(ticketNumber);
                    if(status){
                        System.out.println("Ticket Cancelled Successfully...");
                    }
                    else System.out.println("Invalid Ticket Number....");

                    break;
                case 3:
                    bookingService.showStatus();
                    System.out.println("Showing available seats...");

                    break;
                default:
                    System.out.println("Invalid option! Please enter 1, 2 or 3.");
                    break;
            }
            System.out.print("\nDo you want to make another booking? (Y/N): ");
            char again = sc.next().toUpperCase().charAt(0);
            if (again != 'Y') {
                System.out.println("Thanks For Using Reservation System..");
                break;
            }
        }

    }
}
