package roaster.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Schedule{
    private final List<Assignment> assigments = new ArrayList<>();
    private final List<Shift> unfilled = new ArrayList<>();

    public void assign(Shift shift, Nurse nurse){
        assignments.add(new Assignment(shift, nurse));
    }
    public void addUnfilled(Shift shift){
        unfilled.add(shift);
    }
    public List<Assignment> assignments(){
        return List.copyOf(assignments);
    }
    public List<Shifts> unfilled(){
        return List.copyOf(unfilled);
    }
    public long shiftCount(Nurse nurse){
        rturn assignments.stream()
        .filter(a -> a.nurse().equals(nurse))
        .count();
    }
    public boolean workOn(Nurse nurse, LocalDate date){
        return assignments.stream().anyMatch(a -> a.nurse().equals(nurse) && a.shift().date().equals(date));
    }
    public boolean has(Nurse nurse, Shift shift){
        return assignments.contains(new Assignment(shift, nurse));
    }
}