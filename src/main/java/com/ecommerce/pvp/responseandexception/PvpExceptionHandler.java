package com.ecommerce.pvp.responseandexception;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class PvpExceptionHandler {

   private static final Logger log = LoggerFactory.getLogger(PvpExceptionHandler.class);

    @ExceptionHandler(PVPException.class)
    public ResponseEntity<PvpResponse> handlePvpException(PVPException ex) {
        String requestId = MDC.get("requestId");
        PvpError err = ex.getPvpError();

        // structured log - pass the exception as last argument so stacktrace is recorded
        log.error("PVP error occurred: code={}, type={}, requestId={}",
                err != null ? err.getCode() : 0,
                err != null ? err.getType() : "UNKNOWN",
                requestId, ex);

        PvpResponse body = PvpResponse.error(err, ex.getDetails(), requestId);
        return ResponseEntity.status(ex.getHttpStatus()).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<PvpResponse> handleGeneric(Exception ex) {
        String requestId = MDC.get("requestId");
        log.error("Unhandled error: requestId={}", requestId, ex);
        PvpResponse body = PvpResponse.error(null, ex.getMessage(), requestId);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

}
