package Managers;

import Models.Train;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class TrainManager {
    ArrayList<Train> trains;
    TrainInitializer initializer = new TrainInitializer();
    public TrainManager(Integer trainCount, ArrayList<LinkedHashSet<String>> stops) {
        for (int i = 0; i < trainCount; i++) {
            initializer.createTrain(stops.get(i));
        }
    }

    public Train addTrain(LinkedHashSet<String> stops){
       return initializer.createTrain(stops);
    }

}
