package com.rohith.service;

import java.util.List;

import com.rohith.exception.CustomerException;
import com.rohith.exception.CustomerNotFoundException;
import com.rohith.models.Address;
import com.rohith.models.CreditCard;
import com.rohith.models.Customer;
import com.rohith.models.CustomerDTO;
import com.rohith.models.CustomerUpdateDTO;
import com.rohith.models.Order;
import com.rohith.models.SessionDTO;

public interface CustomerService {

	public Customer addCustomer(Customer customer) throws CustomerException;

	public Customer getLoggedInCustomerDetails(String token) throws CustomerNotFoundException;

	public List<Customer> getAllCustomers(String token) throws CustomerNotFoundException;

	public Customer updateCustomer(CustomerUpdateDTO customer, String token) throws CustomerNotFoundException;

	public Customer updateCustomerMobileNoOrEmailId(CustomerUpdateDTO customerUpdateDTO, String token) throws CustomerNotFoundException;

	public Customer updateCreditCardDetails(String token, CreditCard card) throws CustomerException;

	public SessionDTO updateCustomerPassword(CustomerDTO customerDTO, String token) throws CustomerNotFoundException;

	public SessionDTO deleteCustomer(CustomerDTO customerDTO, String token) throws CustomerNotFoundException;

	public Customer updateAddress(Address address, String type, String token) throws CustomerException;

	public Customer deleteAddress(String type, String token) throws CustomerException, CustomerNotFoundException;

	public List<Order> getCustomerOrders(String token) throws CustomerException;

}
