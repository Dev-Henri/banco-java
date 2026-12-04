package model.entities;

import java.math.BigDecimal;

public class SavingsAccount extends Account {

    public SavingsAccount(String number, String branch, Customer holder) {
        super(number, branch, holder);
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (amount.compareTo(getBalance()) > 0) {
            throw new IllegalStateException("Insufficient balance");
        }
        debit(amount);
    }
}
