package POJO;

public class ResponseCRUDDisk {
    private String method;
    private String href;
    private String templated;

    public ResponseCRUDDisk() {
    }

    public ResponseCRUDDisk(String method, String href, String templated) {
        this.method = method;
        this.href = href;
        this.templated = templated;
    }

    public String getMethod() {
        return method;
    }

    public String getHref() {
        return href;
    }

    public String getTemplated() {
        return templated;
    }
}
