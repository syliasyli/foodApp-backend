package com.foodorder.foodapp.repository;

import com.foodorder.foodapp.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
