package org.main.btrc_simulating_website_project.service;

/** Raised when reading from or writing to a data file fails. */
public class StorageException extends RuntimeException {
    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }
}
