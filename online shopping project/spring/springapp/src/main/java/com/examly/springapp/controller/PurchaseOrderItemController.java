package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

   @Autowired
   private PurchaseOrderItemService purchaseOrderItemService;

   @PostMapping
   public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(
           @RequestBody PurchaseOrderItem item) {

       PurchaseOrderItem saved = purchaseOrderItemService.addPurchaseOrderItem(item);
       return new ResponseEntity<>(saved, HttpStatus.CREATED);
   }


@GetMapping("/order/{orderId}")
   public ResponseEntity<List<PurchaseOrderItem>> getItemsByOrderId(
           @PathVariable int orderId) {

       return ResponseEntity.ok(
purchaseOrderItemService.getItemsByOrderId(orderId));
   }
}