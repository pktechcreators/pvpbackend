package com.ecommerce.pvp.responseandexception;

import org.springframework.http.HttpStatus;

public class PVPException extends RuntimeException {

	
    private final PvpError pvpError;
    private final HttpStatus httpStatus;
    private final Object details; // optional extra info

    public PVPException(PvpError pvpError, HttpStatus httpStatus) {
        this(pvpError, httpStatus, null);
    }

    public PVPException(PvpError pvpError, HttpStatus httpStatus, Object details) {
        super(pvpError != null ? pvpError.getMessage() : null);
        this.pvpError = pvpError;
        this.httpStatus = httpStatus != null ? httpStatus : HttpStatus.INTERNAL_SERVER_ERROR;
        this.details = details;
    }

    public PvpError getPvpError() {
        return pvpError;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public Object getDetails() {
        return details;
    }
}


