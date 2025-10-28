package modern;

import model.Account;
import model.AccountInfo;
import model.PaymentRequest;
import model.PaymentResult;

public interface ModernPaymentInterface {
    PaymentResult processPayment(PaymentRequest request);
    boolean validateAccount(Account account);
    AccountInfo getAccountInfo(Account account);
}