package com.sunita;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.sunita.entities.User;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//@RestController
@EnableJpaAuditing
public class ShopifyApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopifyApplication.class, args);
		
		//User user = new User();
		//user.getId();
		//user.setUsername(null);
		//user.getPassword();
		
		
		
		
	}
	
	//@GetMapping("/")
	//String home()
	//{
	//	return "home";
	//}

}
