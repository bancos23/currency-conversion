package com.example.currencyexchangeservice.controller;

import com.example.currencyexchangeservice.data.CurrencyExchange;
import com.example.currencyexchangeservice.exception.UnmappedExchangeException;
import com.example.currencyexchangeservice.service.ExchangeRateService;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class ExchangeController {

    private final Environment environment;
    private final ExchangeRateService exchangeRateService;

    public ExchangeController(Environment environment, ExchangeRateService exchangeRateService) {
        this.environment = environment;
        this.exchangeRateService = exchangeRateService;
    }

    @GetMapping("/currency-exchange/from/{from}/to/{to}")
    public CurrencyExchange retrieveExchangeValue(
            @PathVariable String from,
            @PathVariable String to
    ){
        BigDecimal rate = exchangeRateService.getExchangeRate(from.toUpperCase(), to.toUpperCase());
        if(rate == null){
            throw new UnmappedExchangeException("Unable to find data for " + from + " to " + to);
        }

        return new CurrencyExchange(
                1L,
                from.toUpperCase(),
                to.toUpperCase(),
                rate,
                environment.getProperty("local.server.port")
        );
    }

}
