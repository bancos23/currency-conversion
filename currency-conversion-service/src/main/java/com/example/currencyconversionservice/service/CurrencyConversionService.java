package com.example.currencyconversionservice.service;

import com.example.currencyconversionservice.data.CurrencyExchangeResponse;
import com.example.currencyconversionservice.exception.NotFoundException;
import com.example.currencyconversionservice.service.proxy.CurrencyExhangeProxy;
import org.springframework.stereotype.Service;

@Service
public class CurrencyConversionService {

    private final CurrencyExhangeProxy currencyExhangeProxy;

    public CurrencyConversionService(CurrencyExhangeProxy currencyExhangeProxy) {
        this.currencyExhangeProxy = currencyExhangeProxy;
    }

    public CurrencyExchangeResponse retrieveExchangeValue(String from, String to) {
        var response = currencyExhangeProxy.getExchangeValue(from, to);
        if (response == null) {
            throw new NotFoundException("Unable to find data for " + from + " to " + to);
        }
        return response;
    }
}
