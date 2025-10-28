package adaptor;

import legacy.LegacyPaymentSystem;
import model.Account;
import model.AccountInfo;
import model.PaymentRequest;
import model.PaymentResult;
import modern.ModernPaymentInterface;

import java.math.BigDecimal;

public class LegacyPaymentAdaptor implements ModernPaymentInterface {
    private LegacyPaymentSystem legacySystem;

    public LegacyPaymentAdaptor(LegacyPaymentSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public PaymentResult processPayment(PaymentRequest request) {
        System.out.println("\n레거시 어댑터를 통한 결제 처리 시작");
        System.out.println("요청: " + request);

        try {
            String accountNumber = request.getAccountId();
            double amount = request.getAmount().doubleValue();

            if (!legacySystem.checkAccountStatus(accountNumber)) {
                return new PaymentResult(
                        false,
                        null,
                        "계좌가 비활성화 상태입니다.",
                        BigDecimal.ZERO);
            }

            double balance = legacySystem.getAccountBalance(accountNumber);
            if(balance < amount) {
                return new PaymentResult(
                        false,
                        null,
                        "잔액이 부족합니다. 현재 잔액: $" + balance,
                        BigDecimal.ZERO);
            }

            legacySystem.makePayment(accountNumber, amount);

            String transactionId = generateTransactionId("LEGACY");
            return new PaymentResult(
                    true,
                    transactionId,
                    "결제가 성곡적으로 처리되었습니다.",
                    request.getAmount());
        } catch (Exception e) {
            return new PaymentResult(
                    false,
                    null,
                    "결제 처리 중 오류가 발생했습니다: " + e.getMessage(),
                    BigDecimal.ZERO);
        }
    }

    @Override
    public boolean validateAccount(Account account) {
        System.out.println("레거시 시스템을 통한 계좌 검증: " + account.getAccountId());
        return legacySystem.checkAccountStatus(account.getAccountId());
    }

    @Override
    public AccountInfo getAccountInfo(Account account) {
        String accountId = account.getAccountId();
        boolean isActive = legacySystem.checkAccountStatus(accountId);
        double balance = legacySystem.getAccountBalance(accountId);
        return new AccountInfo(account, BigDecimal.valueOf(balance), isActive);
    }

    private String generateTransactionId(String prefix) {
        return prefix + "_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
    }
}