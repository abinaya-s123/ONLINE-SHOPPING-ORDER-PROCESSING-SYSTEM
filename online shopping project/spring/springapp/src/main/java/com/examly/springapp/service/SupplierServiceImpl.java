package com.examly.springapp.service;

import com.examly.springapp.model.Supplier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupplierServiceImpl implements SupplierService {

    private List<Supplier> suppliers = new ArrayList<>();
    private int idCounter = 1;

    @Override
    public Supplier addSupplier(Supplier supplier) {
        supplier.setSupplierId(idCounter++);
        suppliers.add(supplier);
        return supplier;
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return suppliers;
    }

    @Override
    public Supplier getSupplierById(int id) {
        return suppliers.stream()
                .filter(s -> s.getSupplierId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Supplier updateSupplier(int id, Supplier updatedSupplier) {
        for (Supplier supplier : suppliers) {
            if (supplier.getSupplierId() == id) {
                supplier.setSupplierName(updatedSupplier.getSupplierName());
                supplier.setContactNumber(updatedSupplier.getContactNumber());
                supplier.setEmail(updatedSupplier.getEmail());
                supplier.setAddress(updatedSupplier.getAddress());
                return supplier;
            }
        }
        return null;
    }
}
