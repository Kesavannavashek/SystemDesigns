package Manager;

import Entity.Booking;
import Entity.Taxi;

import java.util.ArrayList;

public class TaxiManager {
    ArrayList<Taxi> taxis;
    ArrayList<Booking> allBookings;
    private int bookingId = 0;

    public TaxiManager(int numOfTaxis) {
        this.taxis = new ArrayList<>();
        this.allBookings = new ArrayList<>();
        for (int i = 0; i < numOfTaxis; i++) {
            taxis.add(new Taxi(i + 1, 'A', 1, 0, new ArrayList<>()));
        }
    }

    public Integer calculateFare(int distance) {
        if (distance <= 5) {
            return 100;
        } else {
            return 100 + (distance - 5) * 10;
        }
    }

    public Integer calculateDistance(Character start, Character end) {
        return (Math.abs(end - start)) * 15;
    }

    public ArrayList<Taxi> findAvailableTaxi(Integer time) {
        ArrayList<Taxi> availableTaxis = new ArrayList<>();
        for (Taxi taxi : taxis) {
            Integer freeTime = taxi.getFreeTime();
            if (freeTime <= time) availableTaxis.add(taxi);
        }
        return availableTaxis;
    }

    public Taxi pickBestTaxi(Integer time, Character startPoint) {
        Taxi bestTaxi = null;
        int minDistance = Integer.MAX_VALUE;
        int minEarning = Integer.MAX_VALUE;
        ArrayList<Taxi> availableTaxis = findAvailableTaxi(time);
        for (Taxi taxi : availableTaxis) {
            Character currentPoint = taxi.getCurrentCity();
            Integer distance = calculateDistance(startPoint, currentPoint);
            if (distance < minDistance ||
                    (distance == minDistance && taxi.getTotalEarning() < minEarning)) {
                bestTaxi = taxi;
                minDistance = distance;
                minEarning = taxi.getTotalEarning();
            }
        }
        return bestTaxi;
    }

    public void pickSpecificTaxi(Integer taxiId, Character startPoint, Character dropPoint, Integer pickupTime) {
        Taxi taxi;
        try {
            taxi = taxis.get(taxiId - 1);
        } catch (Exception e) {
            System.out.println("No valid Taxis Available!");
            return;
        }
        if (taxi == null) {
            System.out.println("No taxis available....");
            return;
        }
        Integer distance = calculateDistance(startPoint, dropPoint);
        System.out.println("Distance: " + distance);
        Integer fare = calculateFare(distance);
        Integer dropTime = (int) (pickupTime + calculateDropTime(distance)) % 24;
        Booking booking = new Booking(++bookingId, taxi.getTaxiId(), pickupTime, dropTime, startPoint, dropPoint, fare, distance);
        System.out.println("Taxi booked successfully : " + taxi);
        taxi.setCurrentCity(dropPoint);
        taxi.setTotalEarning(taxi.getTotalEarning() + fare);
        taxi.setFreeTime(dropTime);
        taxi.getTripHistory().add(booking);
        allBookings.add(booking);
    }

    public void printAllTaxiDetails() {
        System.out.println("Taxi_ID\t\t\tCurrentCity\t\t\tFreeTime\t\t\tTotalEarnings\t\t\tTripHistory");
        for (Taxi taxi : taxis) {
            System.out.println(taxi.getTaxiId()+"\t\t\t\t\t"+taxi.getCurrentCity()+"\t\t\t\t\t"+taxi.getFreeTime()+"\t\t\t\t\t"+taxi.getTotalEarning()+"\t\t\t\t\t\t"+taxi.getTripHistory().size());
        }
    }

    public ArrayList<Taxi> ListBestTaxis(Character startPoint, Character dropPoint, Integer pickupTime) {
        if (startPoint < 'A' || startPoint > 'F' || dropPoint < 'A' || dropPoint > 'f') {
            System.out.println("Distance Out Of Range....");
            return null;
        }
        ArrayList<Taxi> availableTaxis = findAvailableTaxi(pickupTime);
        if(availableTaxis == null) return null;
        for (Taxi taxi : availableTaxis) {
            System.out.println(taxi);
        }
        return availableTaxis;
    }

    public void bookTaxi(Character startPoint, Character dropPoint, Integer pickupTime) {
        if (startPoint < 'A' || startPoint > 'F' || dropPoint < 'A' || dropPoint > 'f') {
            System.out.println("Distance Out Of Range....");
            return;
        }
        Taxi taxi = pickBestTaxi(pickupTime, startPoint);
        if (taxi == null) {
            System.out.println("No taxis available....");
            return;
        }
        Integer distance = calculateDistance(startPoint, dropPoint);
        Integer fare = calculateFare(distance);
        Integer dropTime = (int) (pickupTime + calculateDropTime(distance)) % 24;
        Booking booking = new Booking(++bookingId, taxi.getTaxiId(), pickupTime, dropTime, startPoint, dropPoint, fare, distance);
        System.out.println("Taxi booked successfully : " + taxi);
        taxi.setCurrentCity(dropPoint);
        taxi.setTotalEarning(taxi.getTotalEarning() + fare);
        taxi.setFreeTime(dropTime);
        taxi.getTripHistory().add(booking);
        allBookings.add(booking);
    }

    private Float calculateDropTime(Integer distance) {
        return ((float) distance) / 50.00f;
    }

    public void printTaxiDetails(Taxi taxi) {
        System.out.println(taxi.toString());
    }
}
