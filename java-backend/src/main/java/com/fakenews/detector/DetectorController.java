package com.fakenews.detector;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api")
public class DetectorController {

    public record NewsRequest(String text) {}

    public record Prediction(String label, double confidence) {}

    private final RestClient restClient = RestClient.create();

    @Value("${detector.api.url}")
    private String apiUrl;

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

    private Prediction callModel(String text) {
        return restClient.post()
                .uri(apiUrl)
                .body(new NewsRequest(text))
                .retrieve()
                .body(Prediction.class);
    }
}