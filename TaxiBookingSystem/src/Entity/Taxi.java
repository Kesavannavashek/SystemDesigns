package Entity;

import java.util.ArrayList;

public class Taxi {
    private Integer taxiId;
    private Character currentCity;
    private Integer freeTime;
    private Integer totalEarning;
    private ArrayList<Booking> tripHistory;

    public Taxi(Integer taxiId, Character currentCity) {
        this.taxiId = taxiId;
        this.currentCity = currentCity;
    }
    public Integer getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(Integer taxiId) {
        this.taxiId = taxiId;
    }

    public Character getCurrentCity() {
        return currentCity;
    }

    public void setCurrentCity(Character currentCity) {
        this.currentCity = currentCity;
    }

    public Integer getFreeTime() {
        return freeTime;
    }

    public void setFreeTime(Integer freeTime) {
        this.freeTime = freeTime;
    }

    public Integer getTotalEarning() {
        return totalEarning;
    }

    public void setTotalEarning(Integer totalEarning) {
        this.totalEarning = totalEarning;
    }

    public ArrayList<Booking> getTripHistory() {
        return tripHistory;
    }

    public void setTripHistory(ArrayList<Booking> tripHistory) {
        this.tripHistory = tripHistory;
    }

    public Taxi(Integer taxiId, Character currentCity, Integer freeTime, Integer totalEarning, ArrayList<Booking> tripHistory) {
        this.taxiId = taxiId;
        this.currentCity = currentCity;
        this.freeTime = freeTime;
        this.totalEarning = totalEarning;
        this.tripHistory = tripHistory;
    }

    @Override
    public String toString() {
        return
                "taxiId=" + taxiId +
                ", currentCity=" + currentCity +
                ", freeTime=" + freeTime +
                ", totalEarning=" + totalEarning +
                ", tripHistory=" + tripHistory ;
    }
}
