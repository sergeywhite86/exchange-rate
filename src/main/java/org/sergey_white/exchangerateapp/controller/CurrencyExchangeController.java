package org.sergey_white.exchangerateapp.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.sergey_white.exchangerateapp.controller.openapi.CurrencyExchangeApi;
import org.sergey_white.exchangerateapp.model.CbrXmlResponse;
import org.sergey_white.exchangerateapp.service.CurrencyExchangeService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@Slf4j
public class CurrencyExchangeController implements CurrencyExchangeApi {

    private final CurrencyExchangeService currencyExchangeService;

    @Override
    public ResponseEntity<CbrXmlResponse> getDailyRates() {
        try {
            CbrXmlResponse response = currencyExchangeService.getDailyRates();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<CbrXmlResponse> getRatesByDate(@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        try {
            CbrXmlResponse response = currencyExchangeService.getRatesByDate(date);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}