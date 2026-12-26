package com.example.fraud;

import java.util.List;
import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api")
public class FraudController {

    private final RestClient ml = RestClient.builder()
            .baseUrl("http://127.0.0.1:8000")
            .requestFactory(new SimpleClientHttpRequestFactory())
            .build();

    private final TransactionRepository repo;

    public FraudController(TransactionRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/check")
    public Map<String, Object> check(@RequestBody Map<String, Double> tx) {
        Map<?, ?> result = ml.post()
                .uri("/predict")
                .contentType(MediaType.APPLICATION_JSON)
                .body(tx)
                .retrieve()
                .body(Map.class);

        double score = ((Number) result.get("risk_score")).doubleValue();
        String decision = score >= 0.8 ? "BLOCK" : score >= 0.5 ? "REVIEW" : "ALLOW";

        repo.save(new TransactionRecord(tx.get("Amount"), score, decision));

        return Map.of("riskScore", score, "decision", decision);
    }

    @GetMapping("/history")
    public List<TransactionRecord> history() {
        return repo.findAll();
    }
}