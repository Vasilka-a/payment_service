package example.paymentservice.service.fee;

import example.paymentservice.entity.FeeRule;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeeRestClient {
    public List<FeeRule> loadFeeRules() {
        //restClient.get()...
        return new ArrayList<>();
    }
}
