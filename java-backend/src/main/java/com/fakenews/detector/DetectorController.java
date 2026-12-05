package com.fakenews.detector;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api")
public class DetectorController {

    public record NewsRequest(String text) {}
    public record Prediction(String label, double confidence) {}

    private final RestClient restClient = RestClient.create();
    private final CheckRecordRepository repository;

    @Value("${detector.api.url}")
    private String apiUrl;

    public DetectorController(CheckRecordRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/health")
    public String health() {
        return "Fake News Detector backend is running!";
    }

    @PostMapping("/check")
    public Prediction check(@RequestBody NewsRequest request) {
        return callModel(request.text());
    }

    @GetMapping("/check")
    public Prediction checkFromBrowser(@RequestParam String text) {
        return callModel(text);
    }

    @GetMapping("/history")
    public List<CheckRecord> history() {
        return repository.findTop20ByOrderByCheckedAtDesc();
    }

    private Prediction callModel(String text) {
        Prediction result = restClient.post()
                .uri(apiUrl)
                .body(new NewsRequest(text))
                .retrieve()
                .body(Prediction.class);

        if (result != null) {
            String shortText = text.length() > 10000 ? text.substring(0, 10000) : text;
            repository.save(new CheckRecord(shortText, result.label(), result.confidence()));
        }
        return result;
    }
}