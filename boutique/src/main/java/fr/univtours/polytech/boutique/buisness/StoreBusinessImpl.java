package fr.univtours.polytech.boutique.buisness;

import fr.univtours.polytech.boutique.model.CartBean;

public class StoreBusinessImpl implements StoreBusiness {
    private final static Double PEN_PRICE = 1.2D;
    private final static Double FELT_PRICE = 1.8D;
    private final static Double RUBBER_PRICE = 2D;;

    @Override
    public CartBean computePrices(CartBean cart) {

        Double cartPrice = cart.getPenNumber() * PEN_PRICE + cart.getFeltNumber() * FELT_PRICE
                + cart.getRubberNumber() * RUBBER_PRICE;

        Double shippingCost = 5D;
        if (cartPrice > 15D) {
            shippingCost = 0D;
        }

        Double totalPrice = cartPrice + shippingCost;

        cart.setCartPrice(cartPrice);
        cart.setShippingCost(shippingCost);
        cart.setTotalPrice(totalPrice);

        return cart;
    }

}
