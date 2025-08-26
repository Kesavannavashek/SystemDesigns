import Models.Lift;
import Models.StandardLift;
import Service.LiftManagement;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Lift management ");
        List<Lift> lifts = new ArrayList<>(Arrays.asList(
                new StandardLift(1,10,0,true, new HashSet<>(Arrays.asList(6, 7, 8, 9, 10))),
                new StandardLift(2,10,0,true, new HashSet<>(Arrays.asList(1, 2, 3, 4, 5))),
                new StandardLift(3,10,0,true, new HashSet<>())
        ));
        LiftManagement liftManagement = new LiftManagement(lifts);
        liftManagement.showLiftDetails();
        while (true){
            System.out.println("Enter your current floor: ");
            int currentFloor = scanner.nextInt();
            System.out.println("Enter your targetFloor: ");
            int target = scanner.nextInt();
            liftManagement.move(currentFloor,target);
            liftManagement.showLiftDetails();

        }
    }
}
