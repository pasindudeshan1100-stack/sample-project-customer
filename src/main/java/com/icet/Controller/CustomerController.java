package com.icet.Controller;

import com.icet.DTO.CustomerDTO;
import com.icet.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@CrossOrigin
public class CustomerController {

    private final CustomerService service;
    public void addCustomer(CustomerDTO customerDTO){

    }
}
