import adaptor.AnotherLegacyPaymentAdaptor;
import adaptor.LegacyPaymentAdaptor;
import legacy.AnotherLegacyPaymentSystem;
import legacy.LegacyPaymentSystem;
import manager.PaymentAdaptorManager;
import model.Account;
import model.AccountInfo;
import model.PaymentRequest;
import model.PaymentResult;
import modern.ModernPaymentInterface;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("🔌 Adaptor 패턴 실습 시작\n");

        // 1. 기본 어댑터 사용
        demonstrateBasicAdaptor();

        // 2. 여러 레거시 시스템 통합
        demonstrateMultipleAdaptors();

        // 3. 어댑터 매니저 사용
        demonstrateAdaptorManager();

        // 4. 오류 처리 시나리오
        demonstrateErrorHandling();

        System.out.println("🔌 Adaptor 패턴 실습 완료!");
    }

    private static void demonstrateBasicAdaptor() {
        System.out.println("=== 1. 기본 어댑터 사용 ===");

        // 레거시 시스템을 현대적 인터페이스로 사용
        ModernPaymentInterface adaptor = new LegacyPaymentAdaptor(new LegacyPaymentSystem());

        // 현대적 방식으로 결제 요청
        PaymentRequest request = new PaymentRequest("ACC123456",
                BigDecimal.valueOf(250.00),
                "USD",
                "온라인 상품 구매");

        PaymentResult result = adaptor.processPayment(request);
        System.out.println("결제 결과: " + result);

        // 계좌 정보 조회
        Account account = new Account("ACC123456", "김고객");
        AccountInfo accountInfo = adaptor.getAccountInfo(account);
        System.out.println("계좌 정보: " + accountInfo);
        System.out.println();
    }

    private static void demonstrateMultipleAdaptors() {
        System.out.println("=== 2. 여러 레거시 시스템 통합 ===");

        // 두 개의 다른 레거시 시스템 사용
        ModernPaymentInterface legacyAdaptor = new LegacyPaymentAdaptor(new LegacyPaymentSystem());
        ModernPaymentInterface anotherAdaptor = new AnotherLegacyPaymentAdaptor(new AnotherLegacyPaymentSystem());

        PaymentRequest request = new PaymentRequest("NEWACCOUNT789",
                BigDecimal.valueOf(150.00),
                "USD",
                "서비스 구독료");

        // 첫 번째 레거시 시스템으로 결제
        System.out.println("--- 첫 번째 레거시 시스템 사용 ---");
        PaymentResult result1 = legacyAdaptor.processPayment(request);
        System.out.println("결과 1: " + result1);

        // 두 번째 레거시 시스템으로 결제
        System.out.println("\n--- 두 번째 레거시 시스템 사용 ---");
        PaymentResult result2 = anotherAdaptor.processPayment(request);
        System.out.println("결과 2: " + result2);
        System.out.println();
    }

    private static void demonstrateAdaptorManager() {
        System.out.println("=== 3. 어댑터 매니저 사용 ===");

        PaymentAdaptorManager manager = new PaymentAdaptorManager();

        System.out.println("지원하는 결제 시스템: " + manager.getSupportedSystems());

        PaymentRequest request = new PaymentRequest("MANAGER001",
                BigDecimal.valueOf(99.99),
                "USD",
                "앱 내 구매");

        // 다양한 시스템으로 결제 시도
        for (String systemType : manager.getSupportedSystems()) {
            System.out.println("\n--- " + systemType + " 시스템 사용 ---");
            PaymentResult result = manager.processPayment(systemType, request);
            System.out.println("결과: " + result);
        }
        System.out.println();
    }

    private static void demonstrateErrorHandling() {
        System.out.println("=== 4. 오류 처리 시나리오 ===");

        ModernPaymentInterface adaptor = new LegacyPaymentAdaptor(new LegacyPaymentSystem());

        // 시나리오 1: 블록된 계좌
        System.out.println("--- 시나리오 1: 블록된 계좌 ---");
        PaymentRequest blockedRequest = new PaymentRequest("BLOCKED123",
                BigDecimal.valueOf(100.00),
                "USD",
                "테스트 구매");

        PaymentResult blockedResult = adaptor.processPayment(blockedRequest);
        System.out.println("블록된 계좌 결과: " + blockedResult);

        // 시나리오 2: 잔액 부족
        System.out.println("\n--- 시나리오 2: 잔액 부족 ---");
        PaymentRequest largeRequest = new PaymentRequest("ACC999",
                BigDecimal.valueOf(999999.00),
                "USD",
                "고액 구매");

        PaymentResult largeResult = adaptor.processPayment(largeRequest);
        System.out.println("고액 결제 결과: " + largeResult);

        // 시나리오 3: 지원하지 않는 시스템
        System.out.println("\n--- 시나리오 3: 지원하지 않는 시스템 ---");
        PaymentAdaptorManager manager = new PaymentAdaptorManager();
        PaymentResult unsupportedResult = manager.processPayment("UNKNOWN", largeRequest);
        System.out.println("지원하지 않는 시스템 결과: " + unsupportedResult);
        System.out.println();
    }
}