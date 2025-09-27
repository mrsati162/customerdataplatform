package com.shibank.customerdataplatform.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.shibank.customerdataplatform.dto.CustomerDataPlatformOnboardingDto;
import com.shibank.customerdataplatform.service.CustomerDataPlatformService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);

    @Autowired
    private CustomerDataPlatformService customerDataPlatformService;

    @KafkaListener(topics = "${spring.kafka.topic-json.name}", groupId = "${spring.kafka.consumer.group-id}", containerFactory = "accountListener")
    public void consume(CustomerDataPlatformOnboardingDto customerDataPlatformOnboardingDto){
        logger.info(String.format("Json message received -> %s", customerDataPlatformOnboardingDto.toString()));
        try {
            customerDataPlatformService.createAccount(customerDataPlatformOnboardingDto);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
