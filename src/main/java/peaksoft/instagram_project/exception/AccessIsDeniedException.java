package peaksoft.instagram_project.exception;

public class AccessIsDeniedException extends RuntimeException{
    public AccessIsDeniedException(String message) {
        super(message);
    }
}
