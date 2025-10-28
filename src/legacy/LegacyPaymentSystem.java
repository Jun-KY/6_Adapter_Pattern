package legacy;

public class LegacyPaymentSystem {
    public void makePayment(String accountNumber, double amount) {
        System.out.println("=== 레거시 결제 시스템 ===");
        System.out.println("계좌번호: " + accountNumber);
        System.out.println("결제금액: $" + amount);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("레거시 시스템 결제 완료!");
    }

    public boolean checkAccountStatus(String accountNumber) {
        System.out.println("레거시 시스템에서 계좌 상태 확인: " + accountNumber);
        return !accountNumber.equals("BLOCKED123");
    }

    public double getAccountBalance(String accountNumber) {
        return accountNumber.hashCode() % 10000 + 1000.0;
    }
}