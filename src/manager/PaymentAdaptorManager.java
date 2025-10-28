package manager;

import adaptor.AnotherLegacyPaymentAdaptor;
import adaptor.LegacyPaymentAdaptor;
import legacy.AnotherLegacyPaymentSystem;
import legacy.LegacyPaymentSystem;
import model.Account;
import model.AccountInfo;
import model.PaymentRequest;
import model.PaymentResult;
import modern.ModernPaymentInterface;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class PaymentAdaptorManager {
    private Map<String, ModernPaymentInterface> adapters;

    public PaymentAdaptorManager() {
        this.adapters = new HashMap<>();
        initializeAdapters();
    }

    private void initializeAdapters() {
        adapters.put("LEGACY", new LegacyPaymentAdaptor(new LegacyPaymentSystem()));
        adapters.put("OTHER", new AnotherLegacyPaymentAdaptor(new AnotherLegacyPaymentSystem()));
    }

    public PaymentResult processPayment(String systemType, PaymentRequest request) {
        ModernPaymentInterface adapter = adapters.get(systemType);
        if (adapter == null) {
            return new PaymentResult(false, null,
                    "지원하지 않는 결제 시스템: " + systemType, BigDecimal.ZERO);
        }
        return adapter.processPayment(request);
    }

    public boolean validateAccount(String systemType, Account account) {
        ModernPaymentInterface adapter = adapters.get(systemType);
        return adapter != null && adapter.validateAccount(account);
    }

    public AccountInfo getAccountInfo(String systemType, Account account) {
        ModernPaymentInterface adapter = adapters.get(systemType);
        if (adapter == null) {
            return null;
        }
        return adapter.getAccountInfo(account);
    }

    public void addAdapter(String systemType, ModernPaymentInterface adapter) {
        adapters.put(systemType, adapter);
        System.out.println("새로운 어댑터 등록: " + systemType);
    }

    public Set<String> getSupportedSystems() {
        return adapters.keySet();
    }
}