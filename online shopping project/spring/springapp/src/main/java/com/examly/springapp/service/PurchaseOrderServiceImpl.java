package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

   private List<PurchaseOrder> orders = new ArrayList<>();
   private int idCounter = 1;

   @Override
   public PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder) {
purchaseOrder.setPurchaseOrderId(idCounter++);
       orders.add(purchaseOrder);
       return purchaseOrder;
   }

   @Override
   public List<PurchaseOrder> getAllPurchaseOrders() {
       return orders;
   }

   @Override
   public PurchaseOrder getPurchaseOrderById(int id) {
       return orders.stream()
               .filter(o -> o.getPurchaseOrderId() == id)
               .findFirst()
               .orElse(null);
   }

   @Override
   public PurchaseOrder updatePurchaseOrder(int id, PurchaseOrder updatedOrder) {
       for (PurchaseOrder order : orders) {
           if (order.getPurchaseOrderId() == id) {
               order.setOrderNumber(updatedOrder.getOrderNumber());
order.setOrderDate(updatedOrder.getOrderDate());
order.setStatus(updatedOrder.getStatus());
order.setSupplier(updatedOrder.getSupplier());
               return order;
           }
       }
       return null;
   }
}