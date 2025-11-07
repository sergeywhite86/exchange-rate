package org.sergey_white.exchangerateapp.controller.openapi;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.sergey_white.exchangerateapp.model.CbrXmlResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Tag(name = "Currency API", description = "API для работы с курсами валют ЦБ РФ")
@RequestMapping("/api/currency")
public interface CurrencyExchangeApi {

    @Operation(summary = "Получить текущие курсы валют", description = "Возвращает курсы валют на текущую дату")
    @GetMapping("/rates")
    ResponseEntity<CbrXmlResponse> getDailyRates();

    @Operation(summary = "Получить курсы валют на дату", description = "Возвращает курсы валют на указанную дату")
    @GetMapping("/rates/{date}")
    ResponseEntity<CbrXmlResponse> getRatesByDate(
            @Parameter(description = "Дата в формате YYYY-MM-DD", example = "2025-11-07")
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date);
}
