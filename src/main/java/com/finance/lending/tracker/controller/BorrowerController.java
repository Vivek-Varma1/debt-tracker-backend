package com.finance.lending.tracker.controller;

import com.finance.lending.tracker.dto.request.CreateBorrowerRequest;
import com.finance.lending.tracker.dto.request.CreateLoanRequest;
import com.finance.lending.tracker.repository.BorrowerRepository;
import com.finance.lending.tracker.service.BorrowerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

    @Autowired
    private BorrowerService borrowerService;


    @GetMapping
    public ResponseEntity<?> getAllBorrowers() {
        return ResponseEntity.ok(borrowerService.getAllBorrowers());
    }

    @GetMapping("/{borrowerId}")
    public ResponseEntity<?> getBorrowerById(@PathVariable Long borrowerId){
        return ResponseEntity.ok(borrowerService.getBorrowerById(borrowerId));
    }

    @GetMapping("/{borrowerId}/total-outstanding")
    public ResponseEntity<?> getTotalAmount(@PathVariable Long borrowerId,
                                            @RequestParam(required = false)LocalDate asOfDate){
        return ResponseEntity.ok(borrowerService.getTotalOutstanding(borrowerId,asOfDate));
    }



    @PostMapping
    public ResponseEntity<?> createBorrower(
            @Valid @RequestBody CreateBorrowerRequest request
    ) {
        return ResponseEntity.ok(borrowerService.createBorrower(request));
    }
//    @PostMapping("/{borrowerId}/loans")
//    public ResponseEntity<?> createLoan(
//            @PathVariable Long borrowerId,
//            @Valid @RequestBody CreateLoanRequest request
//    ) {
//    return ResponseEntity.ok(borrowerService.createLoan(borrowerId,request));
//    }
//    @PostMapping(" /api/loans/{loanId}/close")
//    public ResponseEntity<?> closeLoan(@PathVariable Long loanId){
//        borrowerService.closeLoan(loanId);
//    return ResponseEntity.ok().build();
//    }

    @DeleteMapping("delete/{borrowerId}")
    public ResponseEntity<?> deleteBorrower(@PathVariable Long borrowerId){
        return ResponseEntity.ok(borrowerService.deleteBorrowerById(borrowerId));
    }

}
