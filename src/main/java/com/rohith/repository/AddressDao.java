package com.rohith.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rohith.models.Address;

@Repository
public interface AddressDao extends JpaRepository<Address, Integer>{

}
