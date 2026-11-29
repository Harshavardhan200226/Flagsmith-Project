package com.normal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.normal.model.Customer;
import com.normal.repository.CustomerRepository;
@Service
public class CustomerService{
	@Autowired CustomerRepository customerRepository;
	public Customer addCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	public List<Customer> getAllCustomers(){
		return customerRepository.findAll();
	}
	public Customer getCustomerById(int id) {
		return customerRepository.findById(id).get();
	}
	public Customer updateCustomer(Customer customer) {
		Customer cus=customerRepository.findById(customer.getId()).get();
		cus.setCusName(customer.getCusName());
		cus.setCusAdd(customer.getCusAdd());
		cus.setRole(customer.getRole());
		return cus;
	}
	public String deleteCustomer(int id) {
		Customer cust=customerRepository.findById(id).get();
		customerRepository.delete(cust);
		return "deleted record successfully from the database";
	}
	public Customer getCustomerSalary(int id) {
		Customer c=customerRepository.findById(id).get();
		double monthlysalary=(c.getLPA()*100000)/12.0;
		return c;
	}
	public String getCustomerDetails(String cusName, String company) {
		Customer c=customerRepository.findByCusName(cusName);
		return cusName+" is working from 3 years in this "+company+" company";
	}
}

