package POJO;

public class ResponseUpload {

    private String error;
    private String description;
    private String message;

    public ResponseUpload(String error, String description, String message) {
        this.error = error;
        this.description = description;
        this.message = message;
    }

    public ResponseUpload() {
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
