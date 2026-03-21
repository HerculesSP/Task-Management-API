package school.sptech.taskmanagementapi.dto.response;

import org.springframework.http.ProblemDetail;

import java.time.Instant;

public class ErrorResponse extends ProblemDetail {

    public ErrorResponse(int status, String title, String detail, String code){
        super(status);
        setTitle(title);
        setDetail(detail);
        setProperty("code", code);
        setProperty("timestamp", Instant.now());
    }
}
