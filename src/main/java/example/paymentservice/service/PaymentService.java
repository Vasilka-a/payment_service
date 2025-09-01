package example.paymentservice.service;

import java.util.Currency;

public interface PaymentService {
    void processPayment(double amount, Currency currency, Long recipientId);
}
