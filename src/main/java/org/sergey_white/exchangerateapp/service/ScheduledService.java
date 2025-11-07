package org.sergey_white.exchangerateapp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.sergey_white.exchangerateapp.model.CbrXmlResponse;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@EnableScheduling
@Slf4j
public class ScheduledService {

    private final CurrencyExchangeService currencyExchangeService;

    //    @Scheduled(fixedRate = 5000) - для потестить(коммент уберу потом обязательно)
    @Scheduled(cron = "0 0 00 * * ?")
    public void updateDailyRates() {
        try {
            CbrXmlResponse response = currencyExchangeService.getDailyRates();
            log.info("Scheduled task ready");
            response.getValutes()
                    .forEach(valute ->
                            log.info("Currency: {} {} = {}",
                                    valute.getName(),
                                    valute.getNominal(),
                                    valute.getValue()));

        } catch (Exception e) {
            log.error("Scheduled task: failed to update daily rates: {}", e.getMessage());
        }
    }

    //    @Scheduled(fixedRate = 5000) - для потестить(коммент уберу потом обязательно)
    @Scheduled(cron = "0 0 00 * * ?")
    public void fakeUpdateDailyRates() {
        log.info("Fake task: Я сходил в ЦБ за хлебушком 🍞");
    }

}
