package com.example.HMS.controllers;

import com.example.HMS.models.Bill;
import com.example.HMS.services.billService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bill")
public class billController {
    private final billService billService;

    public billController(billService billService) {
        this.billService = billService;
    }

    @GetMapping("/getAllBills")
    public List<Bill> getAllBill(){
        return billService.getAllBills();
//        return service.getAllBill();
    }

    @PostMapping("/addBill")
    public Bill createPatient(@RequestBody Bill bill){
        return billService.createBill(bill);
//        return service.addBill(Bill);
    }

    @GetMapping("/getBillById/{id}")
    public Bill getBillById(@PathVariable Long id){
        return billService.getBillById(id);
    }
    @DeleteMapping("/deleteBill/{id}")
    public void deleteBill(@PathVariable Long id){
        billService.deleteBill(id);
    }

    @PutMapping("/updateBill/{id}")
    public void updateBill(@PathVariable Long id, @RequestBody Bill bill){
billService.updateBill(id, bill);
    }
}
