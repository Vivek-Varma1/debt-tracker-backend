package com.finance.lending.tracker.emailRemainder;

import com.finance.lending.tracker.model.Borrower;
import com.finance.lending.tracker.model.LoanEntry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LoanRemainderService {
    public Map<Borrower, List<LoanEntry>> borrowerListMap(List<LoanEntry> loanEntries){
        return loanEntries.stream()
                .collect(Collectors.groupingBy(LoanEntry::getBorrower));
    }
}
