package com.shibank.customerdataplatform.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.shibank.customerdataplatform.annotations.Tracing;
import com.shibank.customerdataplatform.dao.CustomerRepository;
import com.shibank.customerdataplatform.dto.CustomerDataPlatformOnboardingDto;
import com.shibank.customerdataplatform.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CustomerDataPlatformService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UCICGeneratorService ucicGeneratorService;

    @Tracing
    public void createAccount(CustomerDataPlatformOnboardingDto customerDataPlatformOnboardingDto) throws JsonProcessingException {
        // Check with the UCIC already information exists
        // if exists push to array
        // IF UCIC not exists create the information along with account number
        // IF UCIC and account Number is already exists throws the error
        Customer customer = customerRepository.findByKycNumber(customerDataPlatformOnboardingDto.getKycNumber());
        if(null == customer) {
            customer = new Customer();
            customer.setUcic(ucicGeneratorService.generateSequence("ucic_sequence"));
            customer.setKycNumber(customerDataPlatformOnboardingDto.getKycNumber());
        }
        Map<String, Object> userData = customerDataPlatformOnboardingDto.getUserData();
        userData.put("status", customerDataPlatformOnboardingDto.getStatus());
        userData.put("applicationId", customerDataPlatformOnboardingDto.getApplicationId());
        userData.put("product", customerDataPlatformOnboardingDto.getProduct());
        userData.put("accountId", customerDataPlatformOnboardingDto.getAccountId());
        List<Map<String, Object>> listOfAccounts = customer.getAccounts();
        if(null == listOfAccounts) {
            listOfAccounts = new ArrayList<>();
        }
        listOfAccounts.add(userData);
        customer.setAccounts(listOfAccounts);
        customerRepository.save(customer);
    }

    @Tracing
    public String test() {
        return "method trace working";
    }

}
