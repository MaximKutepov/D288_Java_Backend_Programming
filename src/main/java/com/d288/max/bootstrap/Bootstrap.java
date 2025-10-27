package com.d288.max.bootstrap;

import com.d288.max.dao.CustomerRepository;
import com.d288.max.dao.DivisionRepository;
import com.d288.max.entities.Customer;
import com.d288.max.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public Bootstrap(CustomerRepository customerRepository,
                     DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (customerRepository.count() == 1) {

            Division florida = divisionRepository.findByDivisionName("Florida");
            Division washington = divisionRepository.findByDivisionName("Washington");
            Division oregon = divisionRepository.findByDivisionName("Oregon");
            Division california = divisionRepository.findByDivisionName("California");
            Division newYork = divisionRepository.findByDivisionName("New York");

            customerRepository.save(new Customer("Gene", "Bryant", "123 Main St", "98001", "555-1234", florida));
            customerRepository.save(new Customer("Jane", "Smith", "456 Oak Ave", "98002", "555-5678", washington));
            customerRepository.save(new Customer("Michael", "Brown", "789 Pine Rd", "98003", "555-9012", oregon));
            customerRepository.save(new Customer("Sarah", "Johnson", "321 Maple Blvd", "98004", "555-3456", california));
            customerRepository.save(new Customer("David", "Lee", "654 Cedar Ln", "98005", "555-7890", newYork));

            System.out.println("Sample customers added successfully!");

        }
    }
}