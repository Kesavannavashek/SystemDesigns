import Managers.TrainManager;
import Managers.UserManager;
import Models.User;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int trainCount = 5;
        ArrayList<LinkedHashSet<String>> stops = new ArrayList<>();
        stops.add(new LinkedHashSet<>(List.of("Chennai", "Salem", "Erode"))) ;
        stops.add(new LinkedHashSet<>(List.of("Trichy", "Thanjavur", "Kumbakonam"))) ;
        stops.add(new LinkedHashSet<>(List.of("Chennai", "Trichy", "Madurai"))) ;
        stops.add(new LinkedHashSet<>(List.of("Chennai", "Salem", "Bangalore"))) ;
        stops.add(new LinkedHashSet<>(List.of("Chennai", "Trichy", "Coimbatore"))) ;
        TrainManager manager = new TrainManager(trainCount,stops);
        UserManager userManager = new UserManager();
        System.out.println("**********WELCOME TO RESERVATION SYSTEM**********");
        System.out.println("Choose option : \n 1.Register 2.Login");
        Integer option = sc.nextInt();
        User user = null;
        if (option == 1) {
            System.out.println("your name : ");
            String name = sc.next();
            System.out.println("your gender: ");
            String gender = sc.next();
            System.out.println("create password: ");
            String pass = sc.next();
            user = userManager.register(name,gender,pass);
            if(user != null){
                System.out.println("Registration Successful...");
                System.out.println("Your user id: "+user.getUserId());
                 user = login();
                if(user == null) System.out.println("No user Found...");
            }
            else System.out.println("Registration Failed....");
        } else if (option == 2) {
             user = login();
            if(user == null){
                System.out.println("No User found..");
                return;
            }
        }
        else{
            System.out.println("No appropriate option...");
        }

        if (user == null)return;


    }

    private static User login(){
        UserManager userManager = new UserManager();
        System.out.println("Enter you userId: ");
        Integer userId = sc.nextInt();
        System.out.println("Enter your password: ");
        String pass = sc.next();
        return userManager.login(userId,pass);

    }

}
