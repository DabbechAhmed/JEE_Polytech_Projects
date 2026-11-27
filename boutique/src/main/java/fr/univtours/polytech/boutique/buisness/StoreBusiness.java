package fr.univtours.polytech.boutique.buisness;

import fr.univtours.polytech.boutique.model.CartBean;

public interface StoreBusiness {
    public CartBean computePrices(CartBean cart);
}
