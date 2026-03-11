package com.klu.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class SupplierOrder {
    @Id
    private int supplierOrderId; // must be manually provided

    private String name;
    private Date date;
    private String status;

    // getters and setters
}