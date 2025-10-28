package adaptor;

import legacy.AnotherLegacyPaymentSystem;
import model.Account;
import model.AccountInfo;
import model.PaymentRequest;
import model.PaymentResult;
import modern.ModernPaymentInterface;

import java.math.BigDecimal;

public class AnotherLegacyPaymentAdaptor implements ModernPaymentInterface {
    private AnotherLegacyPaymentSystem anotherLegacySystem;

    public AnotherLegacyPaymentAdaptor(AnotherLegacyPaymentSystem anotherLegacySystem) {
        this.anotherLegacySystem = anotherLegacySystem;
    }

    @Override
    public PaymentResult processPayment(PaymentRequest request) {
        System.out.println("\n🔄 다른 레거시 어댑터를 통한 결제 처리 시작");
        System.out.println("요청: " + request);

        try {
            // 1. 현대적 형식 → 다른 레거시 형식 변환
            String accId = request.getAccountId();
            float money = request.getAmount().floatValue(); // double → float 변환

            // 2. 계좌 유효성 검사
            if (!anotherLegacySystem.isValidAccount(accId)) {
                return new PaymentResult(false, null,
                        "유효하지 않은 계좌입니다.", BigDecimal.ZERO);
            }

            // 3. 다른 레거시 시스템 호출
            anotherLegacySystem.processTransaction(accId, money);
            anotherLegacySystem.logTransactionHistory(accId);

            // 4. 결과 변환
            String transactionId = generateTransactionId("OTHER");
            return new PaymentResult(true, transactionId,
                    "다른 레거시 시스템을 통한 결제 완료", request.getAmount());

        } catch (Exception e) {
            return new PaymentResult(false, null,
                    "다른 레거시 시스템 결제 실패: " + e.getMessage(), BigDecimal.ZERO);
        }
    }

    @Override
    public boolean validateAccount(Account account) {
        System.out.println("다른 레거시 시스템을 통한 계좌 검증: " + account.getAccountId());
        return anotherLegacySystem.isValidAccount(account.getAccountId());
    }

    @Override
    public AccountInfo getAccountInfo(Account account) {
        String accountId = account.getAccountId();
        boolean isValid = anotherLegacySystem.isValidAccount(accountId);

        // 다른 레거시 시스템은 잔액 조회 기능이 없다고 가정
        BigDecimal estimatedBalance = BigDecimal.valueOf(Math.random() * 5000 + 1000);

        return new AccountInfo(account, estimatedBalance, isValid);
    }

    private String generateTransactionId(String prefix) {
        return prefix + "_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
    }
}