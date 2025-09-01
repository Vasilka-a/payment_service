package example.paymentservice.repository;

import example.paymentservice.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository {
    Optional<User> findUserById(Long userId);
}
