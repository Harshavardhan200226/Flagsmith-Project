package com.normal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.normal.model.Customer;
import com.normal.service.CustomerService;
@RestController
public class CustomerController{
@Autowired CustomerService customerService;
public Customer addCustomer(@RequestBody Customer customer) {
	return customerService.addCustomer(customer);
}
@PostMapping("/addCus")
public List<Customer> getAllCustomers(){
	return customerService.getAllCustomers();
}
@GetMapping("/fetch")
public Customer getCustomerById(int id) {
	return customerService.getCustomerById(id);
}
@PutMapping("/update")
public Customer updateCustomer(@RequestBody Customer customer) {
	return customerService.updateCustomer(customer);
}
@DeleteMapping("/delete")
public String deleteCustomer(@PathVariable int id) {
	return customerService.deleteCustomer(id);
}
@GetMapping("/fetch/salary/{id}")
public Customer getCustomerSalary(int id) {
	return customerService.getCustomerSalary(id);
}
@GetMapping("/fetch/details/{cusName}")
public String getCustomerDetails(String cusName, String company) {
	return customerService.getCustomerDetails(cusName,company);
}
}
