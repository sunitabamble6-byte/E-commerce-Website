package com.sunita.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sunita.entities.Cart;
import com.sunita.entities.Customer;
import com.sunita.entities.Product;
import com.sunita.repositories.CartRepository;
import com.sunita.repositories.CustomerRepository;
import com.sunita.repositories.ProductRepository;
import com.sunita.response_wrapper.CustomResponse;
import com.sunita.response_wrapper.Response;

@Service
public class CartService 
{
	@Autowired
	CartRepository cartRepository;
	@Autowired
	CustomerRepository customerRepository;
	@Autowired
	ProductRepository productRepository;
	@Autowired
	Response response;
	
	public ResponseEntity<CustomResponse> addToCart(long customerId, long productId)
	{
		if(cartRepository.existsByCustomerIdAndProductId(customerId, productId))
		{
			return response.send("This product already in the cart", null, HttpStatus.FOUND);
		}
		else
		{
			Optional<Customer> existingCustomer=customerRepository.findById(customerId);
			Optional<Product> existingProduct=productRepository.findById(productId);
			if(existingCustomer.isPresent() && existingProduct.isPresent())
			{
				Cart cart = new Cart();
				cart.setQuantity(1);
				cart.setCustomer(existingCustomer.get());
				cart.setProduct(existingProduct.get());
				Cart savedCart=cartRepository.save(cart);
				return response.send("Product added to the cart", null, HttpStatus.OK);
			}
			else
			{
				return response.send("Add to cart failed!", null, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}
	}

	
	public ResponseEntity<CustomResponse> getCartItems(long customerId)
	{
		List<Cart> cartItems=cartRepository.findByCustomerId(customerId);
		//cartItems ----> cartItem -----> {id, product_id, customer_id, quantity} ---> here we get only product id, not product
		return response.send("Following cart items found", cartItems, HttpStatus.OK);
	}
	
	public ResponseEntity<CustomResponse> deleteCartItem(long cartId)
	{
	    if(cartRepository.existsById(cartId))
	    {
	        cartRepository.deleteById(cartId);
	        return response.send("Product removed from the cart", null, HttpStatus.OK);
	    }
	    return response.send("Cart item not found", null, HttpStatus.NOT_FOUND);
	}

	public ResponseEntity<CustomResponse> changeQuantity(long cartId, int quantity)
	{
	    if(quantity < 1 || quantity > 5)
	    {
	        return response.send("Quantity must be between 1 and 5", null, HttpStatus.BAD_REQUEST);
	    }
	    Optional<Cart> existingCart = cartRepository.findById(cartId);
	    if(existingCart.isPresent())
	    {
	        Cart cart = existingCart.get();
	        cart.setQuantity(quantity);
	        cartRepository.save(cart);
	        return response.send("Quantity updated", null, HttpStatus.OK);
	    }
	    return response.send("Cart item not found", null, HttpStatus.NOT_FOUND);
	}
}