package com.quarkus.rest;

import com.quarkus.rest.entity.Customer;
import io.quarkus.hibernate.orm.rest.data.panache.PanacheEntityResource;

public interface CustomerResource extends PanacheEntityResource<Customer, Long> {
}