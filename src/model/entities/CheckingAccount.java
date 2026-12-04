package model.entities;

import java.math.BigDecimal;

public class CheckingAccount extends Account {

    private final BigDecimal overdraftLimit;

    public CheckingAccount(String number, String branch, Customer holder, BigDecimal overdraftLimit) {
        super(number, branch, holder);
        if (overdraftLimit == null || overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        }
        this.overdraftLimit = overdraftLimit;
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        BigDecimal available = getBalance().add(overdraftLimit);
        if (amount.compareTo(available) > 0) {
            throw new IllegalStateException("Insufficient balance");
        }
        debit(amount);
    }
}