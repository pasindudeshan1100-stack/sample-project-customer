package com.icet.Service;

import com.icet.DTO.CustomerDTO;
import com.icet.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CustomerService {

    void addCustomer(CustomerDTO customerDTO);
    boolean updateCustomer(CustomerDTO customerDTO);
    boolean deleteById(Integer id);
    CustomerDTO searchById(Integer id);
    List<CustomerDTO> getAllCustomer();
    List<CustomerDTO> searchByName(String name);
}
