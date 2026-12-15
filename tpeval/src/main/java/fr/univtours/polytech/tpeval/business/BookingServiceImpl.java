package fr.univtours.polytech.tpeval.business;

import java.util.List;

import fr.univtours.polytech.tpeval.model.Booking;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class BookingServiceImpl implements BookingService {
    @PersistenceContext(unitName = "gymPU")
    private EntityManager em;

    @Override
    public void saveAll(List<Booking> bookings) {
        for (Booking booking : bookings) {
            em.persist(booking);
        }
    }

    @Override
    public List<Booking> findByEmail(String email) {
        return em.createQuery(
            "SELECT b From Booking b WHERE b.memberEmail= :email ORDER By b.bookingDate DESC",Booking.class
        ).setParameter("email", email).getResultList();
    }

    
    
}
