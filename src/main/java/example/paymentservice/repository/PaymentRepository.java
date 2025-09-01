package example.paymentservice.repository;

import example.paymentservice.entity.Payment;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository {
    void save(Payment payment);
}
