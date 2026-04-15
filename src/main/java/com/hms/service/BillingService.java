package com.hms.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.hms.model.Bill;
import com.hms.repository.BillRepository;

@Service
public class BillingService {

    private final BillRepository billRepository;

    public BillingService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill addBill(Bill bill) {
        return billRepository.save(bill);
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }

    public Bill updateBillStatus(Long id, String status) {
        Bill bill = billRepository.findById(id).orElse(null);
        if (bill != null) {
            bill.setStatus(status);
            return billRepository.save(bill);
        }
        return null;
    }
}
