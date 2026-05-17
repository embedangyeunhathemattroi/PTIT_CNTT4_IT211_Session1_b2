package com.example.b2.controller;

import com.example.b2.model.dto.request.CreateCustomerRequest;
import com.example.b2.model.dto.request.UpdateCustomerRequest;
import com.example.b2.model.dto.response.ApiDataResponse;
import com.example.b2.model.dto.response.CustomerResponse;
import com.example.b2.model.entity.Customer;
import com.example.b2.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    //create customer
    @PostMapping
    public ResponseEntity<ApiDataResponse<CustomerResponse>> createCustomerr(@RequestBody CreateCustomerRequest createCustomerRequest) {
        // gọi service để tạo customer
        CustomerResponse response = customerService.createCustomer(createCustomerRequest);
        return new ResponseEntity<>(
                ApiDataResponse.<CustomerResponse>builder()
                        .success(true)
                        .message("Create customer successfully")
                        .data(response) // dữ liệu trả về
                        .httpStatus(HttpStatus.CREATED)
                        .build(),
                HttpStatus.CREATED
        );
    }

    //update customer
    @PutMapping("/{id}") // PUT dùng để update dữ liệu,lấy id từ URL,lấy dữ liệu update từ body
    public ResponseEntity<ApiDataResponse<CustomerResponse>> updateCustomer(
            @PathVariable Long id,
            @RequestBody UpdateCustomerRequest updateCustomerRequest
    ) {
        try {// // gọi service update
            CustomerResponse response = customerService.updateCustomer(id, updateCustomerRequest);

            return new ResponseEntity<>(
                    ApiDataResponse.<CustomerResponse>builder()
                            .success(true)
                            .httpStatus(HttpStatus.OK)
                            .data(response)
                            .message("Update customer successful")

                            .build(),
                    HttpStatus.OK
            );
        } catch (RuntimeException e) {
            //neu ko ton tai
            return new ResponseEntity<>(
                    ApiDataResponse.<CustomerResponse>builder()
                            .success(false)
                            .httpStatus(HttpStatus.NOT_FOUND)
                            .data(null)
                            .message(e.getMessage())

                            .build(),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    //get customer
    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<CustomerResponse>> getCustomer(@PathVariable Long id) {
        try { // gọi service tìm customer theo id
            CustomerResponse response = customerService.getCustomerById(id);
            return ResponseEntity.ok(// trả dữ liệu nếu tìm thấy
                    ApiDataResponse.<CustomerResponse>builder()
                            .success(true)
                            .httpStatus(HttpStatus.OK)
                            .data(response)
                            .message("GET customer successful")

                            .build()
            );
        } catch (RuntimeException e) {

            return new ResponseEntity<>(
                    ApiDataResponse.<CustomerResponse>builder()
                            .success(false)
                            .message(e.getMessage())
                            .data(null)
                            .httpStatus(HttpStatus.NOT_FOUND)
                            .build(),
                    HttpStatus.NOT_FOUND
            );
        }

    }
}
