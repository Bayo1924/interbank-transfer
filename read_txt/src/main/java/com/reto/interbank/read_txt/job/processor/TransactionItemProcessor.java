package com.reto.interbank.read_txt.job.processor;

import com.reto.interbank.read_txt.job.model.Transaction;
import com.reto.interbank.read_txt.job.model.TransactionBatchRequest;
import com.reto.interbank.read_txt.job.model.TransactionResult;
import com.reto.interbank.read_txt.job.model.TransferDetailResponse;
import com.reto.interbank.read_txt.service.feign.TransactionClient;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/*¿Qué hace?
- Es el componente que maneja la lógica de negocio
- Toma un Transaction (del archivo) y lo convierte a TransactionResult (con llamada al microservicio)
- Llama al microservicio y mapea la respuesta
- Si hay errores, los guarda en un archivo de errores (errors.txt)
- Ejemplo: Transaction → (llama microservicio) → TransactionResult*/
@Component
public class TransactionItemProcessor implements ItemProcessor<Transaction, TransactionResult> {
    
    @Autowired
    private TransactionClient transactionClient;

    /*¿QUÉ PASA CON EL TransactionResult?
    - Spring Batch lo usa automáticamente
    - Cuando el TransactionItemProcessor retorna un TransactionResult, Spring Batch:
      -- Lo recoge automáticamente y lo pasa al siguiente componente en el flujo
      -- Lo agrupa en lotes (chunks) según la configuración
      -- Se lo pasa al Writer cuando el lote está completo*/
    @Override
    public TransactionResult process(@NonNull Transaction transaction) {
        //Convierte Transaction → TransactionBatchRequest
        TransactionBatchRequest request = TransactionBatchRequest.builder()
                .transferId(transaction.getTransferId())
                .date(transaction.getDate())
                .originAccount(transaction.getOriginAccount())
                .destinationAccount(transaction.getDestinationAccount())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .build();

        try {
            ResponseEntity<TransferDetailResponse> response = transactionClient.generateTransferBatch(request);
            TransferDetailResponse responseBody = response.getBody();
            
            //Mapea la respuesta a TransactionResult
            if (responseBody != null) {
                String code = mapStatusToCode(responseBody.getStatus());
                String message = mapStatusToMessage(responseBody.getStatus());
                
                return TransactionResult.builder()
                        .transferId(responseBody.getTransferId())
                        .code(code)
                        .message(message)
                        .build();
            } else {
                return createErrorResult(transaction.getTransferId(), "No response from service");
            }
        } catch (Exception e) {
            String cleanMessage = extractCleanErrorMessage(e);
            return createErrorResult(transaction.getTransferId(), cleanMessage);
        }
    }
    
    private String extractCleanErrorMessage(Exception e) {
        String message = e.getMessage();
        
        // Si es un error de Feign con formato largo, extraer solo el código de error
        if (message != null && message.contains("during [POST]")) {
            // Extraer el código de error del mensaje largo
            if (message.contains("[422]")) {
                return "Error de validación en los datos";
            } else if (message.contains("[400]")) {
                return "Solicitud inválida";
            } else if (message.contains("[401]")) {
                return "No autorizado";
            } else if (message.contains("[403]")) {
                return "Acceso denegado";
            } else if (message.contains("[404]")) {
                return "Servicio no encontrado";
            } else if (message.contains("[500]")) {
                return "Error interno del servidor";
            } else if (message.contains("[503]")) {
                return "Servicio no disponible";
            } else {
                return "Error en la comunicación con el servicio";
            }
        }
        
        // Para otros tipos de errores, devolver el mensaje original pero truncado
        if (message != null && message.length() > 100) {
            return message.substring(0, 100) + "...";
        }
        
        return message != null ? message : "Error desconocido";
    }
    
    private TransactionResult createErrorResult(String transferId, String errorMessage) {
        // Guarda el error en el archivo de errores
        logErrorToFile(transferId, errorMessage);
        
        return TransactionResult.builder()
                .transferId(transferId)
                .code("99")
                .message("ERROR: " + errorMessage)
                .build();
    }
    
    private void logErrorToFile(String transferId, String errorMessage) {
        try {
            // Solo guarda el transferId que falló
            String errorLog = transferId + "\n";
            
            // Usar carpeta temporal con nombre único para evitar conflictos
            String timestamp = String.valueOf(System.currentTimeMillis());
            String errorFilePath = System.getProperty("java.io.tmpdir") + "/failed_transferIds_" + timestamp + ".txt";
            
            // Escribe al archivo de errores
            Files.write(Paths.get(errorFilePath), 
                        errorLog.getBytes(), 
                        StandardOpenOption.CREATE, 
                        StandardOpenOption.APPEND);
        } catch (IOException e) {
            // Por si no se puede escribir al archivo, escribir en consola
            System.err.println("Error writing to error log file: " + e.getMessage());
        }
    }
    
    private String mapStatusToCode(String status) {
        if (status == null) {
            return "99";
        }
        
        if ("SUCCESSFUL".equalsIgnoreCase(status)) {
            return "00";
        } else {
            return "99";
        }
    }
    
    private String mapStatusToMessage(String status) {
        if (status == null) {
            return "ERROR";
        }
        
        if ("SUCCESSFUL".equalsIgnoreCase(status)) {
            return "PROCESSED";
        } else {
            return "ERROR";
        }
    }
}
