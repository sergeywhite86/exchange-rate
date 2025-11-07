package org.sergey_white.exchangerateapp.service;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.sergey_white.exchangerateapp.model.CbrXmlResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
@Slf4j
public class CurrencyExchangeService {

    private final WebClient webClient;
    private final XmlMapper xmlMapper = new XmlMapper();

    public CbrXmlResponse getDailyRates() {
        return getRatesByDate(LocalDate.now());
    }

    public CbrXmlResponse getRatesByDate(LocalDate date) {
        String dateParam = formatDateForCbr(date);

        try {
            String xmlResponse = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/XML_daily.asp")
                            .queryParam("date_req", dateParam)
                            .build())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            return parseXmlResponse(xmlResponse);

        } catch (Exception e) {
            log.error("Error fetching XML rates for date {}: {}", dateParam, e.getMessage());
            throw new RuntimeException("Failed to fetch rates for date: " + dateParam, e);
        }

    }

    private String formatDateForCbr(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return date.format(formatter);
    }

    private CbrXmlResponse parseXmlResponse(String xml) {
        try {
            return xmlMapper.readValue(xml, CbrXmlResponse.class);
        } catch (Exception e) {
            log.error("Error parsing XML response: {}", e.getMessage());
            throw new RuntimeException("Failed to parse XML response", e);
        }
    }

}