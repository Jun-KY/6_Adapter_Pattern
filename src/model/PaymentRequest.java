package model;

import java.math.BigDecimal;

public class PaymentRequest {
    private String accountId;
    private BigDecimal amount;
    private String currency;
    private String description;

    public PaymentRequest(String accountId, BigDecimal amount, String currency, String description) {
        this.accountId = accountId;
        this.amount = amount;
        this.currency = currency;
        this.description = description;
    }

    public String getAccountId() { return accountId; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return String.format("PaymentRequest{accountId='%s', amount=%s %s, description='%s'}",
                accountId, amount, currency, description);
    }
}