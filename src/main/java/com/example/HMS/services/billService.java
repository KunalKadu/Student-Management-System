package com.example.HMS.services;
import com.example.HMS.models.Bill;
import com.example.HMS.models.Patient;
import com.example.HMS.repository.billRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class billService {
    @Autowired
    private final billRepository billRepository;

    private static  final Logger logger= LoggerFactory.getLogger(patientService.class);

    public billService(billRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills(){
        try{
            return billRepository.findAll();
        }catch (Exception e){
            System.out.println("Error message: "+e.getMessage());
            logger.error("An error occurred while fetching all bills:{}", e.getMessage());
            return null;
        }


//        return billRepository.findAll();
    }

    public Bill getBillById(Long id){
        try{
            Optional<Bill> bill = billRepository.findById(id);
            return bill.orElse(null);
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while fetching bill by id {}:{}", e.getMessage());
            return null;
        }
    }
    public Bill createBill(Bill bill){
        try{
            billRepository.save(bill);
            return bill;
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while creating bill {}:{}", e.getMessage());
            return null;
        }
    }
    public void deleteBill(Long id){
        try{
            logger.info("Deleting bill with id :{}",id);
            billRepository.deleteById(id);
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while deleting bill {}:{}", e.getMessage());
        }
    }
    public Bill updateBill(Long id, Bill updatedBill){
        try{
            Optional<Bill> existingBill= billRepository.findById(id);
            if(existingBill.isPresent()){
                Bill b= existingBill.get();
                b.setPatientId(updatedBill.getPatientId());
                b.setAmount(updatedBill.getAmount());
                b.setStatus(updatedBill.getStatus());
                billRepository.save(b);
                return updatedBill;
            }else{
                logger.error("Patient with Id{} not found", id);
                return null;
            }
        }catch(Exception e){
            System.out.println("Error Message: "+e.getMessage());
            logger.error("An error occurred while updating bill {}:{}", e.getMessage());
            return null;
        }
    }
}
