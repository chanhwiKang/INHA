package com.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springboot.domain.Cart;
import com.springboot.repository.CartRepository;

@Service
public class CartServiceImpl implements CartService{

    private final PasswordEncoder passwordEncoder;
	@Autowired
	private CartRepository cartRepository;

    CartServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

	public Cart create(Cart cart) {
		return cartRepository.create(cart);
	}

	
	public Cart read(String cartId) {
		return cartRepository.read(cartId);
	}
	public void update(String cartId, Cart cart) {
		cartRepository.update(cartId, cart);
	}
	public void delete(String cartId) {
		cartRepository.delete(cartId);
	}
}
