package com.hms.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.hms.model.Bill;
import com.hms.service.BillingService;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin
public class BillingController {
    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billingService.getAllBills();
    }

    @PostMapping
    public Bill addBill(@RequestBody Bill bill) {
        return billingService.addBill(bill);
    }
}
