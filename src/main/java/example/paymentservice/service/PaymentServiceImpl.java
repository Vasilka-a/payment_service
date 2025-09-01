package example.paymentservice.service;

import example.paymentservice.entity.Fee;
import example.paymentservice.entity.Payment;
import example.paymentservice.entity.User;
import example.paymentservice.repository.FeeRepository;
import example.paymentservice.repository.PaymentRepository;
import example.paymentservice.repository.UserRepository;
import example.paymentservice.service.cbr.CbrRestClient;
import example.paymentservice.service.fee.FeeService;
import example.paymentservice.service.notification.NotificationRestClient;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Currency;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final FeeService feeService;
    private final FeeRepository feeRepository;
    private final UserRepository userRepository;
    private final NotificationRestClient notificationRestClient;
    private final CbrRestClient cbrRestClient;

    public PaymentServiceImpl(PaymentRepository paymentRepository, FeeService feeService, FeeRepository feeRepository, UserRepository userRepository, NotificationRestClient notificationRestClient, CbrRestClient cbrRestClient) {
        this.paymentRepository = paymentRepository;
        this.feeService = feeService;
        this.feeRepository = feeRepository;
        this.userRepository = userRepository;
        this.notificationRestClient = notificationRestClient;
        this.cbrRestClient = cbrRestClient;
    }

    @Override
    @Transactional
    public void processPayment(double amount, Currency currency, Long recipientId) {
        double amountInRub = amount + cbrRestClient.doRequest().getRates().get(currency.getCode());

        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findUserById(userId).orElseThrow();

        Payment payment = new Payment(amount, user, recipientId);
        paymentRepository.save(payment);

        Fee fee = feeService.calculate(amountInRub, user);
        feeRepository.save(fee);

        try {
            notificationRestClient.notify(payment);
        } catch (Exception e) {
            //do
        }
    }
}
