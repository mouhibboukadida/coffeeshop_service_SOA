package com.coffeshop.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class ExternalService implements IExternalService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    @SuppressWarnings("unchecked")
    public double getTauxChangeEURtoTND() {
        try {
            String url = "https://api.exchangerate-api.com/v4/latest/EUR";
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            if (response != null && response.containsKey("rates")) {
                Map<String, Object> rates = (Map<String, Object>) response.get("rates");
                Object tnd = rates.get("TND");
                if (tnd instanceof Number) {
                    return ((Number) tnd).doubleValue();
                }
            }
        } catch (Exception e) {
            System.out.println("⚠️ Service externe indisponible, fallback 3.4 : " + e.getMessage());
        }
        return 3.4;
    }
}