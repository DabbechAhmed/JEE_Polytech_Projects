package fr.univtours.polytech.tpeval.dao;

import java.util.List;

import fr.univtours.polytech.tpeval.model.GymClass;
import jakarta.ejb.Local;

@Local
public interface GymClassDAO {

    List<GymClass> findAll();

    GymClass findById(int id);

    boolean decrementSpots(int id);

    boolean incrementSpots(int id);
}