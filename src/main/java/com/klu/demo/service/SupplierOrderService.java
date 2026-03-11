package com.klu.demo.service;

import java.util.List;

import com.klu.demo.SupplierOrder;

public interface SupplierOrderService {
    SupplierOrder addSupplierOrder(SupplierOrder order);
    List<SupplierOrder> getAllOrders();
}