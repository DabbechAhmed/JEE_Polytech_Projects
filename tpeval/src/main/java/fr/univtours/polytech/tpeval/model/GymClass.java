package fr.univtours.polytech.tpeval.model;

import java.io.Serializable;



public class GymClass implements Serializable {

    private int id;

    private String name;
    private String coach;
    private String schedule;
    private String category;
    private int availableSpots;
    private String description;
    public GymClass() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCoach() {
        return coach;
    }
    public void setCoach(String coach) {
        this.coach = coach;
    }
    public String getSchedule() {
        return schedule;
    }
    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
   
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public int getAvailableSpots() {
        return availableSpots;
    }
    public void setAvailableSpots(int availableSpots) {
        this.availableSpots = availableSpots;
    }

    public int getPrice() {
    if ("premium".equals(category)) {
        return 10;
    }
    return 5;
}

    


}
