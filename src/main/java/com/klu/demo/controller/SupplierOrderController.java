package com.klu.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.demo.SupplierOrder;
import com.klu.demo.service.SupplierOrderService;

@RestController
@RequestMapping("/supplierorder")
public class SupplierOrderController {
    private final SupplierOrderService service;

    public SupplierOrderController(SupplierOrderService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public SupplierOrder addOrder(@RequestBody SupplierOrder order) {
        return service.addSupplierOrder(order);
    }

    @GetMapping("/all")
    public List<SupplierOrder> getOrders() {
        return service.getAllOrders();
    }
}