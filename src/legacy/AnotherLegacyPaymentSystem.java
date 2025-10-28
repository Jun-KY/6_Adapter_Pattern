package legacy;

public class AnotherLegacyPaymentSystem {
    public void processTransaction(String accId, float money) {
        System.out.println("=== 다른 레거시 시스템 ===");
        System.out.println("Account ID: " + accId);
        System.out.println("Amount: $" + money);

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("다른 레거시 시스템 결제 처리 완료!");
    }

    public boolean isValidAccount(String accId) {
        System.out.println("다른 레거시 시스템 계좌 유효성 검사: " + accId);
        return accId.length() >= 5;
    }

    public void logTransactionHistory(String accId) {
        System.out.println("거래 내역 로깅: " + accId);
    }
}