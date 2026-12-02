package com.sunita.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sunita.entities.Customer;

@Repository
public interface CustomerRepository  extends JpaRepository <Customer , Long>{

	Optional<Customer> findByUserId(long userId);
}
