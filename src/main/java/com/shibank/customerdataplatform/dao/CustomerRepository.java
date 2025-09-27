package com.shibank.customerdataplatform.dao;

import com.shibank.customerdataplatform.entity.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<Customer, String> {

    Customer findByKycNumber(Long kycNumber);
    Customer findByUcic(Long ucic);
}
