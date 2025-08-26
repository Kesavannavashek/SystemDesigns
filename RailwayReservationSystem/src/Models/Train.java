package Models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class Train {
    private Integer trainId;
    private Integer startTime;
    private Integer endTime;
    private LinkedHashSet<String> stoppages;
    private ArrayList<Coach> coach;

    public Train(Integer trainId, LinkedHashSet<String> stoppages, ArrayList<Coach> coach) {
        this.trainId = trainId;
        this.stoppages = stoppages;
        this.coach = coach;
    }

    public Integer getStartTime() {
        return startTime;
    }

    public void setStartTime(Integer startTime) {
        this.startTime = startTime;
    }

    public Integer getEndTime() {
        return endTime;
    }

    public void setEndTime(Integer endTime) {
        this.endTime = endTime;
    }

    public Integer getTrainId() {
        return trainId;
    }

    public void setTrainId(Integer trainId) {
        this.trainId = trainId;
    }

    public HashSet<String> getStoppages() {
        return stoppages;
    }

    public void setStoppages(LinkedHashSet<String> stoppages) {
        this.stoppages = stoppages;
    }

    public ArrayList<Coach> getCoach() {
        return coach;
    }

    public void setCoach(ArrayList<Coach> coach) {
        this.coach = coach;
    }

    public boolean hasStop(String stop){
        return stoppages.contains(stop);
    }
}
