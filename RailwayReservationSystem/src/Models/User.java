package Models;

import java.util.ArrayList;

public class User {
    private Integer userId;
    private String name;
    private String gender;
    private String password;
    private ArrayList<Booking> bookingHistory;

    public User(Integer userId, String name, String gender, String password) {
        this.userId = userId;
        this.name = name;
        this.gender = gender;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public ArrayList<Booking> getBookingHistory() {
        return bookingHistory;
    }

    public void setBookingHistory(ArrayList<Booking> bookingHistory) {
        this.bookingHistory = bookingHistory;
    }
}
