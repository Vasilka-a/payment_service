package example.paymentservice.service.fee;

import example.paymentservice.entity.Fee;
import example.paymentservice.entity.FeeRule;
import example.paymentservice.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeeServiceImpl implements FeeService {
    private final FeeRuleService feeRuleService;

    public FeeServiceImpl(FeeRuleService feeRuleService) {
        this.feeRuleService = feeRuleService;
    }

    public Fee calculate(double amountInRub, User user) {
        List<FeeRule> listFeeRule = feeRuleService.getFeeRules();

        for (FeeRule rules : listFeeRule) {
            if (amountInRub > rules.getMin() && amountInRub < rules.getMax()) {
                return new Fee(amountInRub * rules.getFeePercent() / 100, user);
            }
        }
        throw new RuntimeException("Not found rules");
    }
}

