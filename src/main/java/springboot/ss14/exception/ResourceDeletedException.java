package springboot.ss14.exception;

public class ResourceDeletedException extends RuntimeException {
    public ResourceDeletedException(String message) {
        super(message);
    }
}
