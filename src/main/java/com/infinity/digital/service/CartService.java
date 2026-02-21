package com.infinity.digital.service;

import com.infinity.digital.model.CartItem;

import java.util.Collection;

public interface CartService {
    void add(CartItem item);

    void remove(Long id);

    void update(Long id, int quantity);

    void clear();

    Collection<CartItem> getCartItems();

    int getCount();

    double getAmount();
}
