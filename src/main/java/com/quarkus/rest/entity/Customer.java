package com.quarkus.rest.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Customer extends PanacheEntity {

    @Column
    @NotBlank(message = "Name is required")
    public String firstName;

    @Column
    @NotBlank(message = "Name is required")
    public String lastName;

    @Column
    @NotBlank(message = "Name is required")
    public String mobile;
}

