package com.infinity.digital.service.Impl;

import com.infinity.digital.model.CartItem;
import com.infinity.digital.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@SessionScope
@Service
public class CartServiceImpl implements CartService {
    private Map<Long, CartItem> map = new HashMap<>();

    @Override
    public void add(CartItem item) {
        CartItem existedItem = map.get(item.getProductId());
        if (existedItem != null) {
            existedItem.setQuantity(existedItem.getQuantity() + item.getQuantity());
            existedItem.setAmount(existedItem.getQuantity() * existedItem.getPrice());
        } else {
            map.put(item.getProductId(), item);
        }
    }

    @Override
    public void remove(Long id) {
        map.remove(id);
    }

    @Override
    public void update(Long id, int quantity) {
        CartItem item = map.get(id);
        if (item != null) {
            item.setQuantity(quantity);
            item.setAmount(item.getPrice() * quantity);
        }
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Collection<CartItem> getCartItems() {
        return map.values();
    }

    @Override
    public int getCount() {
        return map.values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    @Override
    public double getAmount() {
        return map.values().stream()
                .mapToDouble(CartItem::getAmount)
                .sum();
    }
}
