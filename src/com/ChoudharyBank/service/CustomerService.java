package com.ChoudharyBank.service;

import com.ChoudharyBank.model.CustomerModel;

import java.util.List;

public interface CustomerService {
    boolean addCustomer(CustomerModel c);
    CustomerModel getCustomerById(String id);
    List<CustomerModel> findAll();
    boolean removeCustomerById(String id);
    boolean updateCustomer(CustomerModel c);
    boolean isCustomerPresent(String id);
}
