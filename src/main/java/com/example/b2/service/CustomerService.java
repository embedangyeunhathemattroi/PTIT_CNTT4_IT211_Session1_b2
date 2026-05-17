package com.example.b2.service;

import com.example.b2.model.dto.request.CreateCustomerRequest;
import com.example.b2.model.dto.request.UpdateCustomerRequest;
import com.example.b2.model.dto.response.CustomerResponse;
import com.example.b2.model.entity.Customer;
import com.example.b2.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CustomerService {
    private final CustomerRepository customerRepository;
    // dùng POST để tạo mới dữ liệu
    public CustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        //kiem tra email trung
        if(customerRepository.existsByEmail(createCustomerRequest.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // gọi service để tạo customer,tạo object customer từ request
        Customer customer = Customer.builder().name(createCustomerRequest.getName())
                .email(createCustomerRequest.getEmail())
                .build();

        customerRepository.save(customer);//luu db

        // trả response về client,
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .build();
    }

    // dùng PUT để update dữ liệu
    public CustomerResponse updateCustomer(Long id,UpdateCustomerRequest updateCustomerRequest) {
        //tìm customer theo id
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setName(updateCustomerRequest.getName());
        customer.setEmail(updateCustomerRequest.getEmail());
        customerRepository.save(customer);
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .build();


    }

    //get by id
    public CustomerResponse getCustomerById(Long id) {
        //      // tìm customer theo id
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
        return CustomerResponse.builder().id(customer.getId()).name(customer.getName()).email(customer.getEmail()).build();
    }
}
