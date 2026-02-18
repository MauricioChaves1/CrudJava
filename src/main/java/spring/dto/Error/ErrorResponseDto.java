package spring.dto.Error;

public class ErrorResponseDto {

    private int status;
    private String message;

    public ErrorResponseDto(int status, String error, String message) {

        this.status = status;
        this.message = message;

    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
