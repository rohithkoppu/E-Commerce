package com.rohith.service;

import com.rohith.models.CustomerDTO;
import com.rohith.models.SellerDTO;
import com.rohith.models.SessionDTO;
import com.rohith.models.UserSession;


public interface LoginLogoutService {

	public UserSession loginCustomer(CustomerDTO customer);

	public SessionDTO logoutCustomer(SessionDTO session);

	public void checkTokenStatus(String token);

	public void deleteExpiredTokens();


	public UserSession loginSeller(SellerDTO seller);

	public SessionDTO logoutSeller(SessionDTO session);


}
