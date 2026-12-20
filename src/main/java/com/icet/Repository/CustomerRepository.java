package com.icet.Repository;

import com.icet.Entity.CustomerEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CustomerRepository extends CrudRepository {
    List<CustomerEntity> findByName(String name);
}
