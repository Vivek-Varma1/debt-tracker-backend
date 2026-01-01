package com.finance.lending.tracker.service;

import com.finance.lending.tracker.InterestCalculator;
import com.finance.lending.tracker.customExceptionHandler.ApiException;
import com.finance.lending.tracker.customExceptionHandler.ResourceNotFoundException;
import com.finance.lending.tracker.dto.BorrowerDetailResponse;
import com.finance.lending.tracker.dto.BorrowerSummaryResponse;
import com.finance.lending.tracker.dto.LoanSummaryResponse;
import com.finance.lending.tracker.dto.TotalOutstandingResponse;
import com.finance.lending.tracker.dto.request.CreateBorrowerRequest;
import com.finance.lending.tracker.dto.request.CreateLoanRequest;
import com.finance.lending.tracker.emailRemainder.EmailService;
import com.finance.lending.tracker.model.Borrower;
import com.finance.lending.tracker.model.LoanEntry;
import com.finance.lending.tracker.model.LoanStatus;
import com.finance.lending.tracker.model.Payment;
import com.finance.lending.tracker.repository.BorrowerRepository;
import com.finance.lending.tracker.repository.LoanEntryRepository;
import com.finance.lending.tracker.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class BorrowerServiceImpl implements BorrowerService{
//    @Autowired
    private final BorrowerRepository borrowerRepository;

//    @Autowired
    private final LoanAggregationService loanAggregationService;

    private  final EmailService emailService;

    private final LoanEntryRepository loanEntryRepository;


    private final PaymentRepository paymentRepository;
//    @Autowired
//    private ModelMapper modelMapper;


    public BorrowerServiceImpl(
            BorrowerRepository borrowerRepository,
            LoanAggregationService loanAggregationService, EmailService emailService,
            LoanEntryRepository loanEntryRepository, PaymentRepository paymentRepository
    ) {
        this.borrowerRepository = borrowerRepository;
        this.loanAggregationService = loanAggregationService;
        this.emailService = emailService;
        this.loanEntryRepository = loanEntryRepository;
        this.paymentRepository = paymentRepository;
    }



    @Override
    public List<BorrowerSummaryResponse> getAllBorrowers() {
//        List<Borrower> borrowersList=borrowerRepository.findAll();
//        List<BorrowerSummaryResponse> borrowerSummaryResponseList=borrowersList.stream()
//                .map(borrower ->
//                        modelMapper.map(borrower, BorrowerSummaryResponse.class))
//                .toList();

        List<BorrowerSummaryResponse> borrowerSummaryResponseList=new ArrayList<>();
        borrowerRepository.findAll().forEach(borrower -> {
            BorrowerSummaryResponse borrowerSummaryResponse=
                    new BorrowerSummaryResponse(
                            borrower.getId(),
                            borrower.getName(),
                            borrower.getMobileNumber()
                    );
            borrowerSummaryResponseList.add(borrowerSummaryResponse);
        });
        return borrowerSummaryResponseList;
    }

    @Override
    public BorrowerDetailResponse getBorrowerById(Long borrowerId) {

        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Borrower", "borrowerId", borrowerId)
                );
        List<LoanEntry> loans =
                loanEntryRepository.findByBorrowerIdAndLoanStatus(
                        borrowerId, LoanStatus.ACTIVE);


        List<LoanSummaryResponse> loanSummaryResponses = new ArrayList<>();

        for (LoanEntry loan : loans) {
            loanSummaryResponses.add(
                    new LoanSummaryResponse(
                            loan.getId(),
                            loan.getPrincipalAmount(),
                            loan.getInterestRate(),
                            loan.getStartDate(),
                            loan.getLoanStatus()
                    )
            );

        }

        return new BorrowerDetailResponse(
                borrowerId,
                borrower.getName(),
                borrower.getMobileNumber(),
                loanSummaryResponses
        );

    }

    @Override
    public TotalOutstandingResponse getTotalOutstanding(Long borrowerId, LocalDate asOfDate) {

        if(asOfDate==null){
            asOfDate=LocalDate.now();
        }

        return new TotalOutstandingResponse(
                borrowerId,
                loanAggregationService.calculateTotalOutstandingAmount(borrowerId,asOfDate),
                asOfDate
        );
    }

    @Override
    public BorrowerSummaryResponse createBorrower(CreateBorrowerRequest request) {
        Borrower borrower=new Borrower();
        borrower.setName(request.getName());
        borrower.setMobileNumber(request.getMobileNumber());
        borrower.setEmail(request.getEmail());
//        borrower.setUser();
        Borrower savedBorrower= borrowerRepository.save(borrower);


        return new BorrowerSummaryResponse(
                savedBorrower.getId(),
                savedBorrower.getName(),
                savedBorrower.getMobileNumber()
        );
    }

    @Override
    public LoanSummaryResponse createLoan(Long borrowerId, CreateLoanRequest request) {
        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Borrower", "borrowerId", borrowerId)
                );


        LoanEntry loanEntry=new LoanEntry();
        loanEntry.setBorrower(borrower);
        loanEntry.setPrincipalAmount(request.getPrincipalAmount());
        loanEntry.setInterestRate(request.getInterestRate());
        loanEntry.setStartDate(request.getStartDate());
        loanEntry.setLoanStatus(LoanStatus.ACTIVE);

        LoanEntry savedLoanEntry =loanEntryRepository.save(loanEntry);

    emailService.sendLoanTakenEmail(
            borrower.getEmail(),
            borrower.getName(),
            "Vivek",
            loanEntry.getPrincipalAmount(),
            loanEntry.getInterestRate(),
            loanEntry.getStartDate().toString()
    );


        return new LoanSummaryResponse(
                savedLoanEntry.getId(),
                savedLoanEntry.getPrincipalAmount(),
                savedLoanEntry.getInterestRate(),
                savedLoanEntry.getStartDate(),
                savedLoanEntry.getLoanStatus()
        );

    }

    @Override
    @Transactional
    public void closeLoan(Long loanId) {
        LoanEntry loanEntry=loanEntryRepository.findById(loanId).orElseThrow(() ->
                new ResourceNotFoundException("Loan", "loanId", loanId)
        );

        if(loanEntry.getLoanStatus() == LoanStatus.CLOSED){
            throw new ApiException("Loan is already Closed");
        }

        loanEntry.setLoanStatus(LoanStatus.CLOSED);
        loanEntryRepository.save(loanEntry);

    }

    @Override
    public BorrowerSummaryResponse deleteBorrowerById(Long borrowerId) {
        Borrower borrower=borrowerRepository.findById(borrowerId)
                        .orElseThrow(()->new ResourceNotFoundException("Borrower","BoroowerId",borrowerId));


        if (loanEntryRepository.existsByBorrowerIdAndLoanStatus(
                borrowerId, LoanStatus.ACTIVE)) {
            throw new ApiException("Cannot delete borrower with active loans");
        }

        // ✅ Correct order (inside TX)
        paymentRepository.deleteByLoanEntry_Borrower_Id(borrowerId);
        loanEntryRepository.deleteByBorrowerId(borrowerId);
        borrowerRepository.delete(borrower);

        return new BorrowerSummaryResponse(
                borrowerId,
                borrower.getName(),
                borrower.getMobileNumber()
        );
    }


}
