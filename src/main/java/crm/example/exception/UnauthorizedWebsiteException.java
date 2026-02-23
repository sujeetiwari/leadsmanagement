package crm.example.exception;

public class UnauthorizedWebsiteException extends RuntimeException {
    public UnauthorizedWebsiteException() {
        super("Unauthorized website");
    }
}

