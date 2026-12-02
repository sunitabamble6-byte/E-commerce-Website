package com.sunita.services;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.sunita.dtos.VerifyPaymentRequest;
import com.sunita.entities.Cart;
import com.sunita.entities.OrderItem;
import com.sunita.repositories.CartRepository;
import com.sunita.repositories.CustomerRepository;
import com.sunita.repositories.OrderItemRepository;
import com.sunita.repositories.OrderRepository;
import jakarta.annotation.PostConstruct;
import org.json.JSONObject;
import com.razorpay.Order;
import com.razorpay.Payment;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

 
@Service
public class PaymentService {
	
   @Value("${razorpay.api.key}")
   private String apiKey ;
   @Value("${razorpay.api.secret}")
   private String apiSecret ;
  
   private RazorpayClient razorpayClient;
  
   @Autowired
   private CustomerRepository customerRepository;
   @Autowired
   private OrderRepository orderRepository;
   @Autowired
   private OrderItemRepository orderItemRepository;
   @Autowired
   private CartRepository cartRepository;
  
   @PostConstruct
   public void init() throws RazorpayException {
   	razorpayClient = new RazorpayClient(apiKey, apiSecret);
   }
  
   public JSONObject createOrder(int amount , String currency , long customerId) throws RazorpayException
   {
       JSONObject orderRequest  = new JSONObject();
       orderRequest.put("amount", amount*100);
       orderRequest.put("currency", currency);
       orderRequest.put("receipt",
               "receipt_" + customerId + "_" + System.currentTimeMillis());
        Order order =  razorpayClient.orders.create(orderRequest); //this is razorpay Order not our entity
        return order.toJson();
   }
  
   public ResponseEntity<?> verifyPayment(VerifyPaymentRequest request)
           throws RazorpayException {
       JSONObject options = new JSONObject();
       options.put("razorpay_order_id", request.getRazorpayOrderId());
       options.put("razorpay_payment_id", request.getRazorpayPaymentId());
       options.put("razorpay_signature", request.getRazorpaySignature());
       System.out.println(options);
       boolean isValid = Utils.verifyPaymentSignature(options, apiSecret); //import Utils from razorpay
       if(!isValid){
           return ResponseEntity.badRequest().body("Invalid Signature");
       }
       // Payment is genuine
       com.sunita.entities.Order order = new com.sunita.entities.Order();
       order.setCustomer(customerRepository.findById(request.getCustomerId()).get());
       order.setPaymentId(request.getRazorpayPaymentId());
       order.setRazorpayOrderId(request.getRazorpayOrderId());
       order.setPaymentStatus("PAID");
       Payment payment = razorpayClient.payments.fetch(request.getRazorpayPaymentId());
       int amountInPaise = payment.get("amount");
       order.setTotalAmount(amountInPaise / 100.0);
       order.setOrderDate(LocalDateTime.now());
       orderRepository.save(order);
       List<Cart> cartItems = cartRepository.findByCustomerId(request.getCustomerId());
       for (Cart cart : cartItems) {
           OrderItem item = new OrderItem();
           item.setOrder(order);
           item.setProduct(cart.getProduct());
           item.setQuantity(cart.getQuantity());
           item.setPrice(cart.getProduct().getPrice());
           orderItemRepository.save(item);
       }
       cartRepository.deleteAll(cartItems);
      
       return ResponseEntity.ok("Verified");
   }
}