package learntrack.exception;

public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String entityName, int id) {
        super(entityName + " is not found with the provided id: " + id);
    }
}

