package Managers;

import Models.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

public class TrainInitializer {
    private Integer trainId = 0;
    public Train createTrain(LinkedHashSet<String> stoppages){
        ArrayList<Coach> coaches = createCoaches(10,60);
        return new Train(++trainId,stoppages,coaches);
    }

    public ArrayList<Coach> createCoaches(int waitlistCount,int seatCount){
        ArrayList<Coach> coaches = new ArrayList<>();
        HashMap<Integer,Boolean> seats = new HashMap<>();
        for (int i = 1; i <= seatCount ; i++) {
            seats.put(i,false);
        }
        coaches.add(new AcCoach(waitlistCount,seats,"AC"));
        coaches.add(new NonAcCoach(waitlistCount,seats,"NONAC"));
        coaches.add(new Seater(waitlistCount,seats,"SEATER"));
        return coaches;
    }
}
