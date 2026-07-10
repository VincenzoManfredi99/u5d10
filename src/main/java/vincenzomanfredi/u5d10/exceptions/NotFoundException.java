package vincenzomanfredi.u5d10.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(Long id) {
        super("Elemento con ID " + id + " non trovato!");
    }
}
