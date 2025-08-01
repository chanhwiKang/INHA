package com.springboot.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springboot.domain.Cart;
import com.springboot.domain.CartItem;
import com.spring.exception.BookIdException;
import com.springboot.domain.Book;
import com.springboot.service.BookService;
import com.springboot.service.CartService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping(value = "/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String requestCartId(HttpServletRequest request) {
        System.out.println("aaa");
        String sessionid = request.getSession(true).getId();
        return "redirect:/cart/" + sessionid;
    }

    @PostMapping
    public @ResponseBody Cart create(@RequestBody Cart cart) {
        System.out.println("bbb");
        return cartService.create(cart);
    }

    @GetMapping("/{cartId}")
    public String requestCartList(@PathVariable(value = "cartId") String cartId,
                                  Model model) {
        System.out.println("ccc");
        Cart cart = cartService.read(cartId);
        model.addAttribute("cart", cart);
        return "cart";
    }

    @Autowired
    private BookService bookService;
    
    @PutMapping("/{cartId}")
    public @ResponseBody Cart read(@PathVariable(value = "cartId") String cartId) {
        System.out.println("dddd");
        return cartService.read(cartId);
    }
    
    @PutMapping("/book/{bookId}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void addCartByNewItem(@PathVariable("bookId") String bookId, HttpServletRequest request) {
    	String sessionId = request.getSession(true).getId();
    	Cart cart = cartService.read(sessionId);
    	if(cart == null) {
    		cart = cartService.create(new Cart(sessionId));
    	}
    	Book book = bookService.getBookById(bookId);
    	if(book == null) {
    		throw new IllegalArgumentException(new BookIdException(bookId));
    	}
    	cart.addCartItem(new CartItem(book));
    	cartService.update(sessionId, cart);
    }
    
    @DeleteMapping("/book/{bookId}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void removeCartByItem(@PathVariable("bookId") String bookId,
                                 HttpServletRequest request) {
        String sessionId = request.getSession(true).getId();  // 장바구니 ID 가져오기
        Cart cart = cartService.read(sessionId);              // 장바구니 내 모든 정보 가져오기

        if (cart == null)
            cart = cartService.create(new Cart(sessionId));

        Book book = bookService.getBookById(bookId);          // bookId 정보 가져오기
        if (book == null)
            throw new IllegalArgumentException(new BookIdException(bookId));

        cart.removeCartItem(new CartItem(book));              // 장바구니에 bookId 도서 삭제하기
        cartService.update(sessionId, cart);                  // 장바구니 갱신하기
    }
    
    @DeleteMapping("/{cartId}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteCartList(@PathVariable("cartId") String cartId) {
    	cartService.delete(cartId);
    }

}
