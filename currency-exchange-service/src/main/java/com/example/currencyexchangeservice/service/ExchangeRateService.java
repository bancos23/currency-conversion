package com.example.currencyexchangeservice.service;

import com.example.currencyexchangeservice.data.ExchangeRateApiResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ExchangeRateService {

    private static final String API_URL = "https://api.exchangerate-api.com/v4/latest/";
    private final RestTemplate restTemplate;

    public ExchangeRateService() {
        this.restTemplate = new RestTemplate();
    }

    public BigDecimal getExchangeRate(String from, String to) {
        String url = API_URL + from;
        ExchangeRateApiResponse response = restTemplate.getForObject(url, ExchangeRateApiResponse.class);

        if (response == null || response.getRates() == null) {
            return null;
        }

        BigDecimal rate = response.getRates().get(to);
        if (rate != null) {
            return rate.setScale(6, RoundingMode.HALF_UP);
        }

        return null;
    }
}

