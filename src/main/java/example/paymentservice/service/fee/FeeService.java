package example.paymentservice.service.fee;

import example.paymentservice.entity.Fee;
import example.paymentservice.entity.User;

public interface FeeService {
    Fee calculate(double amountInRub, User user);
}
