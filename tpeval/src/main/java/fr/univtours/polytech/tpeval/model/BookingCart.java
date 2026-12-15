package fr.univtours.polytech.tpeval.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BookingCart implements Serializable {
     private List<GymClass> classes;

    public BookingCart() {
        this.classes = new ArrayList<>();
    }

    public List<GymClass> getClasses() {
        return classes;
    }

    public void addClass(GymClass gc){
        this.classes.add(gc);
    }

    public boolean contains(int classId){
        return classes.stream().filter((gc)-> gc.getId()==classId).findFirst().isPresent();
    }

    public void removeClass(int classId){
        classes.removeIf((gc)->gc.getId()==classId);
    }

    public int getNumberOfClasses(){
        return classes.size();
    }

    public int getTotalPrice() {
    return classes.stream()
        .mapToInt(GymClass::getPrice)
        .sum();
}

}
