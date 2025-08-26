package Managers;

import Models.User;

import java.util.ArrayList;
import java.util.Objects;

public class UserManager {
    private Integer userCount=0;
    ArrayList<User> users;
    public User register(String name,String gender,String pass){
        User user = new User(++userCount,name,gender,pass);
        return user;
    }

    public User login(Integer userId,String pass){
        for (User user : users){
            if(Objects.equals(user.getUserId(), userId) && Objects.equals(user.getPassword(), pass)){
                return user;
            }
        }
        return null;
    }
}
