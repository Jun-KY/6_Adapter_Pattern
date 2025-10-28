package model;

import java.math.BigDecimal;

public class AccountInfo {
    private Account account;
    private BigDecimal balance;
    private boolean isActive;

    public AccountInfo(Account account, BigDecimal balance, boolean isActive) {
        this.account = account;
        this.balance = balance;
        this.isActive = isActive;
    }

    public Account getAccount() { return account; }
    public BigDecimal getBalance() { return balance; }
    public boolean isActive() { return isActive; }

    @Override
    public String toString() {
        return String.format("AccountInfo{account=%s, balance=%s, active=%s}",
                account, balance, isActive);
    }
}