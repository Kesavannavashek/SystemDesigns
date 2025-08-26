package Entity;

public abstract class Flight {
    private String flightName;
    private Integer businessSeatCount;
    private Integer economySeatCount;
    private Integer economyPrice;
    private Integer businessPrice;
    private Integer foodPrice;
    private Integer economyCounter;

    public Flight(String flightName, Integer businessSeatCount, Integer economySeatCount, Integer economyPrice, Integer businessPrice, Integer foodPrice, Integer economyCounter, Integer businessCounter) {
        this.flightName = flightName;
        this.businessSeatCount = businessSeatCount;
        this.economySeatCount = economySeatCount;
        this.economyPrice = economyPrice;
        this.businessPrice = businessPrice;
        this.foodPrice = foodPrice;
        this.economyCounter = economyCounter;
        this.businessCounter = businessCounter;
    }

    private Integer businessCounter;

    public Integer getEconomyCounter() {
        return economyCounter;
    }

    public void setEconomyCounter(Integer economyCounter) {
        this.economyCounter = economyCounter;
    }

    public Integer getBusinessCounter() {
        return businessCounter;
    }

    public void setBusinessCounter(Integer businessCounter) {
        this.businessCounter = businessCounter;
    }

    public Integer getFoodPrice() {
        return foodPrice;
    }

    public void setFoodPrice(Integer foodPrice) {
        this.foodPrice = foodPrice;
    }


    public void increaseEconomyBookingCounter(){
        this.economyCounter++;
    }

    public void decreaseEconomyBookingCounter(){
        this.economyCounter--;
    }

    public void increaseBusinessBookingCounter(){
        this.businessCounter++;
    }

    public void decreaseBusinessBookingCounter(){
        this.businessCounter--;
    }



    public String getFlightName() {
        return flightName;
    }

    public void setFlightName(String flightName) {
        this.flightName = flightName;
    }

    public Integer getBusinessSeatCount() {
        return businessSeatCount;
    }

    public void setBusinessSeatCount(Integer businessSeatCount) {
        this.businessSeatCount = businessSeatCount;
    }

    public Integer getEconomySeatCount() {
        return economySeatCount;
    }

    public void setEconomySeatCount(Integer economySeatCount) {
        this.economySeatCount = economySeatCount;
    }

    public Integer getEconomyPrice() {
        return economyPrice;
    }

    public void setEconomyPrice(Integer economyPrice) {
        this.economyPrice = economyPrice;
    }

    public Integer getBusinessPrice() {
        return businessPrice;
    }

    public void setBusinessPrice(Integer businessPrice) {
        this.businessPrice = businessPrice;
    }
}
