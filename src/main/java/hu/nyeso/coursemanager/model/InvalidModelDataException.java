package hu.nyeso.coursemanager.model;

public class InvalidModelDataException extends RuntimeException {

    public InvalidModelDataException(String message) {
        super(message);
    }
}
