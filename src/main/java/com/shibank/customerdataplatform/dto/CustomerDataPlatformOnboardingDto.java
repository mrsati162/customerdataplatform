package com.shibank.customerdataplatform.dto;

import lombok.*;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

@Data
@Validated
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class CustomerDataPlatformOnboardingDto {

    private Long kycNumber;

    private Long ucic;

    private Long applicationId;

    private Long accountId;

    private String status;

    private String product;

    private Map<String, Object> userData;

    private List<String> errors;

}
