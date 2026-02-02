package POJO;

public class ResponseErrorDisk {
    private String error;
    private String description;
    private String message;

    public ResponseErrorDisk() {
    }

    public ResponseErrorDisk(String error, String description, String message) {
        this.error = error;
        this.description = description;
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public String getDescription() {
        return description;
    }

    public String getMessage() {
        return message;
    }
}
