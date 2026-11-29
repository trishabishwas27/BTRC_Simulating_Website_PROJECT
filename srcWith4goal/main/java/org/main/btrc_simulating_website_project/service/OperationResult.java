package org.main.btrc_simulating_website_project.service;

/** Outcome of a business operation: success flag plus a message for the user. */
public class OperationResult {
    private final boolean success;
    private final String message;

    private OperationResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public static OperationResult ok(String message) { return new OperationResult(true, message); }
    public static OperationResult fail(String message) { return new OperationResult(false, message); }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}
