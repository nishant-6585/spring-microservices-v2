package com.nishant.microservices.currency_conversion_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class CurrenctConversionrControiller {

    @GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
   public CurrencyConversion calculateCurrencyConversion(
           Long id,
           @PathVariable String from,
           @PathVariable String to,
           @PathVariable BigDecimal quantity,
           @PathVariable BigDecimal conversionMultiple,
           @PathVariable BigDecimal totalCalculatedAmount,
           @PathVariable String environment
    ) {
        CurrencyConversion currencyConversion = new CurrencyConversion(1001L, from, to, quantity, BigDecimal.ONE, BigDecimal.ONE, "");
        return currencyConversion;
    }

}
