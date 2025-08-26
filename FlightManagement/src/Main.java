import Entity.Ticket;
import Service.BookingManager;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("|---------**FLIGHT RESERVATION SYSTEM**---------|");
        BookingManager bookingManager =  new BookingManager();
        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("1.BOOK TICKET \n 2.CANCEL TICKET");
            System.out.print("Enter any option : ");
            int option = sc.nextInt();
            switch (option){
                case 1:
                    System.out.println("Enter your userId: ");
                    int userId = sc.nextInt();
                    System.out.println("Enter the flight name (101,102) :");
                    String flightName = sc.next();
                    System.out.println("Enter your desired class (BUSINESS/ECONOMY) :");
                    char classType = sc.next().toUpperCase().charAt(0);
                    System.out.println("Do you want our food service (Y/N) :");
                    boolean isMealOpted = sc.next().toUpperCase().charAt(0) == 'Y';
                    Ticket ticket = bookingManager.bookTicket(flightName,userId,classType,isMealOpted);
                    if(ticket == null){
                        System.out.println("Ticket booked failed!");
                    }
                    else {
                        System.out.println("Ticket booked successfully. Your ticket ID is: "+ticket.getTicketId());
                    }
                    break;
                case 2:
                    System.out.println("Enter your userId: ");
                    userId = sc.nextInt();
                    System.out.println("Enter the flight name to cancel (101,102) :");
                    flightName = sc.next();
                    LinkedList<Ticket> list = bookingManager.showAllTicketForCustomer(userId,flightName);
                    int idx = 0;
                    for (Ticket ticket1 : list){
                        System.out.print(++idx+" .");
                        System.out.println(ticket1);
                        System.out.println();
                    }
                    System.out.println("Select Ticket to cancel : ");
                    int num = sc.nextInt();
                    bookingManager.cancelTicket(list,num);
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }

            System.out.println("Do You want to continue? (Y/N) :");
            char op = sc.next().toUpperCase().charAt(0);
            if(op == 'N'){
                System.out.println("Thank you!");
                break;
            }
        }
    }
}
