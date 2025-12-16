package com.ecommerce.pvp.responseandexception;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PvpResponse {

    private String status;     // "success", "error", "warn"
    private Integer code;
    private String message;
    private Object data;
    private List<PvpResponse> statuses;  // optional: for list responses

    private String requestId;
    private String timestamp;

    private static final Map<Integer, String> ERROR_MAP = new HashMap<>();
    private static final Map<Integer, String> SUCCESS_MAP = new HashMap<>();

    static {
        for (PvpError error : PvpError.values()) {
            ERROR_MAP.put(error.getCode(), error.getMessage());
        }
        for (PvpSuccess success : PvpSuccess.values()) {
            SUCCESS_MAP.put(success.getCode(), success.getMessage());
        }
    }

    public PvpResponse() {}

    public PvpResponse(String status, Integer code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }

    // ---------- FACTORY: from enum only (no data) ----------

    public static PvpResponse from(Object responseCode, String requestId) {
        if (responseCode instanceof PvpSuccess successCode) {
            Integer code = successCode.getCode();
            String message = SUCCESS_MAP.getOrDefault(code, "Unknown success code");
            return singleStatus("success", code, message, requestId);
        } else if (responseCode instanceof PvpError errorCode) {
            Integer code = errorCode.getCode();
            String message = ERROR_MAP.getOrDefault(code, "Unknown error code");
            return singleStatus("error", code, message, requestId);
        } else {
            return singleStatus("error", 500, "Invalid response code", requestId);
        }
    }

    private static PvpResponse singleStatus(String status, Integer code, String message, String requestId) {
        PvpResponse wrapper = new PvpResponse();
        wrapper.statuses = List.of(new PvpResponse(status, code, message));
        wrapper.requestId = requestId;
        wrapper.timestamp = Instant.now().toString();
        return wrapper;
    }

    // ---------- FACTORY: list of statuses (no data) ----------

    public static PvpResponse listResponse(List<PvpResponse> statuses, String requestId) {
        PvpResponse response = new PvpResponse();
        response.statuses = statuses;
        response.requestId = requestId;
        response.timestamp = Instant.now().toString();
        return response;
    }

    // ---------- FACTORY: data response (typical REST) ----------

    public static PvpResponse success(PvpSuccess successCode, Object data, String requestId) {
        PvpResponse response = new PvpResponse();
        response.status = "success";
        response.code = successCode.getCode();
        response.message = successCode.getMessage();
        response.data = data;
        response.requestId = requestId;
        response.timestamp = Instant.now().toString();
        return response;
    }

    public static PvpResponse error(PvpError errorCode, Object details, String requestId) {
        PvpResponse response = new PvpResponse();
        response.status = "error";
        if (errorCode != null) {
            response.code = errorCode.getCode();
            response.message = errorCode.getMessage();
        } else {
            response.code = 500;
            response.message = "Internal Server Error";
        }
        response.data = details; // you can pass a Map with extra info
        response.requestId = requestId;
        response.timestamp = Instant.now().toString();
        return response;
    }

    // ---------- GETTERS / SETTERS ----------

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getCode() { return code; }
    public void setCode(Integer code) { this.code = code; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }

    public List<PvpResponse> getStatuses() { return statuses; }
    public void setStatuses(List<PvpResponse> statuses) { this.statuses = statuses; }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
