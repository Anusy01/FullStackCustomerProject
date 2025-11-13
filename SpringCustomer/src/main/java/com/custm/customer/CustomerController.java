package com.custm.customer;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // POST http://localhost:8086/customers
    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.save(customer);
    }

    // GET http://localhost:8086/customers/{id}
    @GetMapping(path = "/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        return customerService.getCustomer(id);
    }

    // PUT http://localhost:8086/customers/{id}
    @PutMapping(path = "/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        return customerService.update(id, customer);
    }

    // DELETE http://localhost:8086/customers/{id}
    @DeleteMapping(path = "/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        return customerService.delete(id);
    }

    // GET http://localhost:8086/customers
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
}
