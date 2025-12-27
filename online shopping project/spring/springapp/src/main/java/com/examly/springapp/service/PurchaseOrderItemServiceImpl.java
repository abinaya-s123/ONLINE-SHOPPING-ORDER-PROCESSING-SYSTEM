package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

   private List<PurchaseOrderItem> items = new ArrayList<>();
   private int idCounter = 1;

   @Override
   public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
item.setPurchaseOrderItemId(idCounter++);
       items.add(item);
       return item;
   }

   @Override
   public List<PurchaseOrderItem> getItemsByOrderId(int orderId) {
List<PurchaseOrderItem> result = new ArrayList<>();
       for (PurchaseOrderItem item : items) {
           if (item.getPurchaseOrder() != null &&
item.getPurchaseOrder().getPurchaseOrderId() == orderId) {
               result.add(item);
           }
       }
       return result;
   }
}