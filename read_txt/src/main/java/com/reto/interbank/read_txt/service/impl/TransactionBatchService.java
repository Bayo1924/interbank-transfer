package com.reto.interbank.read_txt.service.impl;

import com.reto.interbank.read_txt.job.model.TransactionResult;
import com.reto.interbank.read_txt.job.writer.TransactionItemWriter;
import com.reto.interbank.read_txt.service.ITransactionBatchService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionBatchService implements ITransactionBatchService {
  @Autowired
  private JobLauncher jobLauncher;
  @Autowired
  private Job processTransactionJob;
  @Autowired
  private TransactionItemWriter writer;

  @Override
  public List<TransactionResult> processTransactions() throws JobInstanceAlreadyCompleteException,
      JobExecutionAlreadyRunningException,
      JobParametersInvalidException,
      JobRestartException {

    //Limpia los resultados anteriores de otro batch
    writer.clearResults();
    JobParameters jobParameters = new JobParametersBuilder()
        .addLong("time", System.currentTimeMillis())
        .toJobParameters();
    jobLauncher.run(processTransactionJob, jobParameters);
    List<TransactionResult> results = writer.getResults();
    writer.writeResultsToFile(results);
    return results;
  }

  @Override
  public void writeResultsToFile(List<TransactionResult> results) {
    writer.writeResultsToFile(results);
  }

  @Override
  public List<TransactionResult> retryFailedTransactions() throws JobInstanceAlreadyCompleteException,
      JobExecutionAlreadyRunningException, JobParametersInvalidException, JobRestartException {
    return writer.retryFailedTransactions();
  }
}
