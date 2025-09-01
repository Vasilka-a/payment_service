package example.paymentservice.service.fee;

import example.paymentservice.entity.FeeRule;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class FeeRuleServiceImpl implements FeeRuleService {
    private final FeeRestClient feeRestClient;
    private volatile List<FeeRule> listFeeRule;

    public FeeRuleServiceImpl(FeeRestClient feeRestClient) {
        this.feeRestClient = feeRestClient;
        this.listFeeRule = getDefaultRules();
    }

    @Scheduled(cron = "0 0 10 * * *")
    public void loadFeeRules() {
        try {
            List<FeeRule> newRules = feeRestClient.loadFeeRules();
            if (!newRules.isEmpty()) {
                this.listFeeRule = newRules;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override
    public List<FeeRule> getFeeRules() {
        return listFeeRule;
    }

    public List<FeeRule> getDefaultRules() {
        return Arrays.asList(new FeeRule(1, 1000, 15));
    }
}

