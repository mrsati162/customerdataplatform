package com.shibank.customerdataplatform.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.util.List;
import java.util.Map;

@Document(collection = "customer")
@Getter
@Setter
@Data
@TypeAlias("customerData")
public class Customer {

    @Id
    @Indexed(unique = true)
    private Long ucic;
    private Long kycNumber;
    private List<Map<String, Object>> accounts;

}
