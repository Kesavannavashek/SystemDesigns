package Service;

import Entity.Flight;
import Entity.Flight101;
import Entity.Flight102;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class FlightManager {

    ArrayList<Flight> flights;
    HashMap<String,Flight> flightSelector;

    public FlightManager() {
        this.flights = new ArrayList<>();
        this.flightSelector = new HashMap<>(); // Initialize the map first

        // Now you can put entries into it
        Flight flight101 = new Flight101("101", 2, 10, 1000, 3000, 500, 0, 0);
        Flight flight102 = new Flight102("102", 1, 20, 700, 3500, 700, 0, 0);

        flightSelector.put("101", flight101);
        flightSelector.put("102", flight102);

        flights.add(flight101);
        flights.add(flight102);
    }

}
