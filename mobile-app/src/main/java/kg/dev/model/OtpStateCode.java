package kg.dev.model;

public enum OtpStateCode {
    EXPIRED(1), FAILED(2), NOT_FOUND(3), REACHED_MAX_ATTEMPTS(4), NOT_MATCHED(5);
    private int code;

    OtpStateCode(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
