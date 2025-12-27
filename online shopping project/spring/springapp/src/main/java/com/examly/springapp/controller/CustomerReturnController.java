package com.examly.springapp.controller;

import com.examly.springapp.model.CustomerReturn;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private List<CustomerReturn> customerReturns = new ArrayList<>();
    private long idCounter = 1;

    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(
            @RequestBody CustomerReturn customerReturn) {

        customerReturn.setCustomerReturnId(idCounter++);
        customerReturns.add(customerReturn);
        return new ResponseEntity<>(customerReturn, HttpStatus.CREATED);
    }

   
    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
        if (customerReturns.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(customerReturns);
    }

    @GetMapping("/{id}")
public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id) {

    for (CustomerReturn cr : customerReturns) {
        if (cr.getCustomerReturnId().equals(id)) {
            return ResponseEntity.ok(cr);   
        }
    }
    return ResponseEntity.notFound().build(); 
}

}
