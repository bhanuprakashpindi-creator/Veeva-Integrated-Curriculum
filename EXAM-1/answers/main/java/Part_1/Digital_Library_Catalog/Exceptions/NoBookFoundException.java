package Part_1.Digital_Library_Catalog.Exceptions;

public class NoBookFoundException extends RuntimeException {
    public NoBookFoundException(String message) {
        super(message);
    }
}
