package fr.univtours.polytech.tpeval.business;

import java.util.List;

import fr.univtours.polytech.tpeval.model.Booking;
import jakarta.ejb.Local;

@Local
public interface BookingService {
    void saveAll(List<Booking> bookings);
    List<Booking> findByEmail(String email);
}
