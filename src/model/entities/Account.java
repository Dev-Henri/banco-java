package model.entities;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Account {

    private final String number;
    private final String branch;
    private final Customer holder;
    private BigDecimal balance;

    public Account(String number, String branch, Customer holder) {
        this.number = requiredText(number, "number");
        this.branch = requiredText(branch, "branch");
        if (holder == null) {
            throw new IllegalArgumentException("Holder is required");
        }
        this.holder = holder;
        this.balance = BigDecimal.ZERO;
    }

    public String getNumber() {
        return number;
    }

    public String getBranch() {
        return branch;
    }

    public Customer getHolder() {
        return holder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    private String requiredText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value;
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance = balance.add(amount);
    }

    public abstract void withdraw(BigDecimal amount);

    protected void debit(BigDecimal amount) {
        balance = balance.subtract(amount);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Account account = (Account) o;
        return Objects.equals(number, account.number) && Objects.equals(branch, account.branch);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(number);
        result = 31 * result + Objects.hashCode(branch);
        return result;
    }

    @Override
    public String toString() {
        return "Account{" +
                "number='" + number + '\'' +
                ", branch='" + branch + '\'' +
                ", holder=" + holder.getName() +
                ", balance=" + balance +
                '}';
    }
}
