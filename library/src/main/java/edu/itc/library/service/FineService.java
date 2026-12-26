package edu.itc.library.service;

import edu.itc.library.domain.FeePolicy;
import edu.itc.library.domain.Fine;
import edu.itc.library.domain.Loan;
import edu.itc.library.domain.Money;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class FineService {
    private final FeePolicy policy;

    public FineService(FeePolicy policy) {
        this.policy = policy;
    }

    /** The amount comes from the injected policy; no fine is issued when there is nothing to pay. */
    public Optional<Fine> assess(Loan loan, LocalDate today) {
        Money amount = policy.compute(loan, today);
        return amount.isPositive()
                ? Optional.of(new Fine(loan, amount, today))
                : Optional.empty();
    }
}
