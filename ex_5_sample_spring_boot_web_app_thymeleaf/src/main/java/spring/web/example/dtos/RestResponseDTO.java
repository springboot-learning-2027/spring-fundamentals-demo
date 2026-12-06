package spring.web.example.dtos;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import spring.web.example.dtos.error.ErrorDetailsDTO;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "timestamp", "status", "personCount", "nextPersonId", "response", "errorDetails" })
public class RestResponseDTO {

    private final String timestamp;
    private final String status;
    private final int personCount;
    private final int nextPersonId;
    private final Map<Integer, PersonDTO> response;
    private final ErrorDetailsDTO errorDetails;

    public String getTimestamp() {
        return timestamp;
    }

    public String getStatus() {
        return status;
    }

    public int getPersonCount() {
        return personCount;
    }

    public int getNextPersonId() {
        return nextPersonId;
    }

    public Map<Integer, PersonDTO> getResponse() {
        return response;
    }

    public ErrorDetailsDTO getErrorDetails() {
        return errorDetails;
    }

    @Override
    public String toString() {
        return "RestResponseDTO [timestamp=" + timestamp + ", status=" + status + ", personCount=" + personCount
                + ", nextPersonId=" + nextPersonId + ", response=" + response + ", errorDetails=" + errorDetails + "]";
    }

    public RestResponseDTO(String status, int personCount, int nextPersonId,
            Map<Integer, PersonDTO> response, ErrorDetailsDTO errorDetails) {
        this.timestamp = LocalDateTime.now().toString();
        this.status = status;
        this.personCount = personCount;
        this.nextPersonId = nextPersonId;
        this.response = response;
        this.errorDetails = errorDetails;
    }

}
