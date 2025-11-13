package com.custm.customer;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
	 @Autowired
	    private CustomerRepository customerRepository;

	    public Customer save(Customer c) {
	        return customerRepository.save(c);
	    }

	    public Customer getCustomer(Long id) {
	        return customerRepository.findById(id).orElse(null);
	    }

	    public Customer update(Long id, Customer payload) {
	        return customerRepository.findById(id).map(c -> {
	            c.setName(payload.getName());
	            c.setPhone(payload.getPhone());
	            c.setEmail(payload.getEmail());
	            return customerRepository.save(c);
	        }).orElse(null);
	    }

	    public String delete(Long id) {
	        customerRepository.deleteById(id);
	        return "Entity deleted has the Id=" + id;
	    }

	    public List<Customer> getAllCustomers() {
	        return customerRepository.findAll();
	    }
}
