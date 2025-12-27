package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

   @Autowired
   private PurchaseOrderService purchaseOrderService;

   
   @PostMapping
   public ResponseEntity<PurchaseOrder> addPurchaseOrder(
           @RequestBody PurchaseOrder purchaseOrder) {

       PurchaseOrder saved = purchaseOrderService.addPurchaseOrder(purchaseOrder);
       return new ResponseEntity<>(saved, HttpStatus.CREATED);
   }


   @GetMapping
   public ResponseEntity<List<PurchaseOrder>> getAllPurchaseOrders() {
       return ResponseEntity.ok(purchaseOrderService.getAllPurchaseOrders());
   }


   @GetMapping("/{id}")
   public ResponseEntity<PurchaseOrder> getPurchaseOrderById(
           @PathVariable int id) {

 PurchaseOrder order = purchaseOrderService.getPurchaseOrderById(id);
       return ResponseEntity.ok(order);
   }

   
   @PutMapping("/{id}")
   public ResponseEntity<PurchaseOrder> updatePurchaseOrder(
           @PathVariable int id,
           @RequestBody PurchaseOrder purchaseOrder) {

       PurchaseOrder updated = purchaseOrderService.updatePurchaseOrder(id, purchaseOrder);
       return ResponseEntity.ok(updated);
   }
}  