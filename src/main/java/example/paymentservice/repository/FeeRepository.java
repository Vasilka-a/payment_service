package example.paymentservice.repository;

import example.paymentservice.entity.Fee;
import org.springframework.stereotype.Repository;

@Repository
public interface FeeRepository {
    void save(Fee fee);
}
