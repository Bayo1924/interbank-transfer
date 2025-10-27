package com.reto.interbank.read_txt.service;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;

import java.util.List;

public interface ITransactionBatchService {
  List<TransactionResult> processTransactions() throws JobInstanceAlreadyCompleteException,
      JobExecutionAlreadyRunningException, JobParametersInvalidException,
      JobRestartException;

  void writeResultsToFile(List<TransactionResult> results);

  List<TransactionResult> retryFailedTransactions() throws JobInstanceAlreadyCompleteException,
      JobExecutionAlreadyRunningException, JobParametersInvalidException,
      JobRestartException;

}
