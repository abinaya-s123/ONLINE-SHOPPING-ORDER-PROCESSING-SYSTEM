package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrder;
import java.util.List;

public interface PurchaseOrderService {

   PurchaseOrder addPurchaseOrder(PurchaseOrder purchaseOrder);
   List<PurchaseOrder> getAllPurchaseOrders();
   PurchaseOrder getPurchaseOrderById(int id);
   PurchaseOrder updatePurchaseOrder(int id, PurchaseOrder purchaseOrder);
}