import java.util.List;

public class Task5 {

    // FIX: Added logger instead of using printStackTrace()
    private static final Logger logger =
            LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {

        try {

            // FIX: Handle expected validation failure without throwing
            // unnecessary RuntimeException.
            if (doc == null) {
                logger.warn("Validation failed: document is null");
                return ValidationResult.invalid("Document is null");
            }

            String content = doc.extractContent();

            // FIX: Handle empty content safely as validation failure.
            if (content == null || content.isEmpty()) {
                logger.warn("Validation failed: empty document content");
                return ValidationResult.invalid("Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {

            // FIX: Replaced printStackTrace() with structured logging
            // for unexpected runtime errors.
            logger.error("Unexpected error during validation", e);

            // FIX: Avoid returning null to prevent NullPointerException
            // in caller methods.
            return ValidationResult.invalid("Unexpected validation error");
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Added null-safe validation check before calling isValid()
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // FIX: Do not silently swallow exceptions.
                // Log batch validation errors properly.
                logger.error("Error occurred while validating batch document", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return ValidationResult.valid();
    }

    private void saveResult(ValidationResult result) {
        // existing save logic
    }
}

/*
 * Minimal placeholder class added because original source
 * models were not provided in assignment.
 */
class Document {

    public String extractContent() {
        return "";
    }
}

class ValidationResult {

    private boolean valid;
    private String message;

    private ValidationResult(boolean valid, String message) {
        this.valid = valid;
        this.message = message;
    }

    public static ValidationResult valid() {
        return new ValidationResult(true, null);
    }

    public static ValidationResult invalid(String message) {
        return new ValidationResult(false, message);
    }

    public boolean isValid() {
        return valid;
    }

    public String getMessage() {
        return message;
    }
}

/*
 * Minimal logger implementation added only because external
 * SLF4J dependency was not provided in assignment.
 */
class Logger {

    public void warn(String message) {
        System.out.println("WARN: " + message);
    }

    public void error(String message, Exception e) {
        System.out.println("ERROR: " + message);
        e.printStackTrace();
    }
}

class LoggerFactory {

    public static Logger getLogger(Class<?> clazz) {
        return new Logger();
    }
}