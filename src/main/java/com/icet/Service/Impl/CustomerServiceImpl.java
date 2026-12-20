package com.icet.Service.Impl;

import com.icet.DTO.CustomerDTO;
import com.icet.Entity.CustomerEntity;
import com.icet.Repository.CustomerRepository;
import com.icet.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    ModelMapper mapper=new ModelMapper();

    @Override
    public void addCustomer(CustomerDTO customerDTO) {
        CustomerEntity customerEntity=mapper.map(customerDTO, CustomerEntity.class);
         repository.save(customerEntity);
    }

    @Override
    public boolean updateCustomer(CustomerDTO customerDTO) {
        return false;
    }

    @Override
    public boolean deleteById(Integer id) {
         repository.deleteById(id);
         return true;
    }

    @Override
    public CustomerDTO searchById(Integer id) {
        Optional customerEntity=repository.findById(id);
        CustomerDTO customerDTO=mapper.map(customerEntity, CustomerDTO.class);
        return customerDTO;
    }

    @Override
    public List<CustomerDTO> getAllCustomer() {
        Iterable <CustomerEntity> customerEntityList=repository.findAll();
        ArrayList<CustomerDTO> customerList=new ArrayList<>();
        customerEntityList.forEach(customerEntity -> customerList.add(mapper.map(customerEntity, CustomerDTO.class)));
        return customerList;
    }

    @Override
    public List<CustomerDTO> searchByName(String name) {
        Iterable<CustomerEntity>customerEntityIterable= repository.findByName(name);
        ArrayList<CustomerDTO>customerList=new ArrayList<>();
        customerEntityIterable.forEach(customerEntity -> customerList.add(mapper.map(customerEntity, CustomerDTO.class)) );
        return customerList;
    }
}
