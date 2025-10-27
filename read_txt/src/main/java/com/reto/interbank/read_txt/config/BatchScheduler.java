package com.reto.interbank.read_txt.config;

import com.reto.interbank.read_txt.service.ITransactionBatchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BatchScheduler {

  private static final Logger logger = LoggerFactory.getLogger(BatchScheduler.class);

  @Autowired
  private ITransactionBatchService batchService;

  /**
   * Ejecuta el proceso de transacciones todos los días a las 6:00 PM
   * Formato cron: segundo minuto hora día mes díaSemana
   * 0 0 18 * * ? = todos los días a las 18:00:00
   */
  @Scheduled(cron = "0 0 18 * * ?")
  public void executeBatchJob() {
    try {
        batchService.processTransactions();
        logger.info("Batch ejecutado exitosamente");
    } catch (Exception e) {
        e.getStackTrace();
    }
  }
}

