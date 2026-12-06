package spring.web.example.dtos.error;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "timestamp", "error", "cause" })
public class ErrorDetailsDTO {

    private final String timestamp;
    private final String error;
    private final String cause;

    public String getTimestamp() {
        return timestamp;
    }

    public String getError() {
        return error;
    }

    public String getCause() {
        return cause;
    }

    public ErrorDetailsDTO(String error, String cause) {
        timestamp = LocalDateTime.now().toString();
        this.error = error;
        this.cause = cause;
    }

    @Override
    public String toString() {
        return "ErrorDetailsDTO [timestamp=" + timestamp + ", error=" + error + ", cause=" + cause + "]";
    }

}
