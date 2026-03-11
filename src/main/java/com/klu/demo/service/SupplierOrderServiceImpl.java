package com.klu.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.demo.SupplierOrder;
import com.klu.demo.repository.SupplierOrderRepository;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {
    private final SupplierOrderRepository repo;

    public SupplierOrderServiceImpl(SupplierOrderRepository repo) {
        this.repo = repo;
    }

    @Override
    public SupplierOrder addSupplierOrder(SupplierOrder order) {
        return repo.save(order);
    }

    @Override
    public List<SupplierOrder> getAllOrders() {
        return repo.findAll();
    }
}