package model;

import java.math.BigDecimal;

public class PaymentResult {
    private boolean success;
    private String transactionId;
    private String message;
    private BigDecimal processedAmount;

    public PaymentResult(boolean success, String transactionId, String message, BigDecimal processedAmount) {
        this.success = success;
        this.transactionId = transactionId;
        this.message = message;
        this.processedAmount = processedAmount;
    }

    public boolean isSuccess() { return success; }
    public String getTransactionId() { return transactionId; }
    public String getMessage() { return message; }
    public BigDecimal getProcessedAmount() { return processedAmount; }

    @Override
    public String toString() {
        return String.format("PaymentResult{success=%s, transactionId='%s', message='%s', amount=%s}",
                success, transactionId, message, processedAmount);
    }
}