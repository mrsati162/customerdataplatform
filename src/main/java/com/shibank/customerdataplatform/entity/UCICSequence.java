package com.shibank.customerdataplatform.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ucic_sequence")
@Getter
@Setter
@Data
public class UCICSequence {

    @Id
    private String id;

    private long seq;
}
