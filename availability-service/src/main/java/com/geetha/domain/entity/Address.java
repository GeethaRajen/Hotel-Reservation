package com.geetha.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Embeddable
public class Address {
    @Column(length = 100)
    private String street;

    @Column(length = 30)
    private String city;

    @Column(length = 30)
    private String state;

    @Column(length = 30)
    private Integer pincode;
}