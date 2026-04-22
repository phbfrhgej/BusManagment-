import java.util.Set;
import java.util.regex.Pattern;

public class InputValidator {
    private static final Pattern ID_PATTERN = Pattern.compile("^[A-Za-z0-9_-]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

    public static String validateNonEmpty(String input, String fieldName) {
        if (input == null || input.isBlank()) {
            return fieldName + " cannot be empty.";
        }
        return null;
    }

    public static String validateId(String input, String fieldName, Set<String> existingIds) {
        String error = validateNonEmpty(input, fieldName);
        if (error != null) {
            return error;
        }
        if (!ID_PATTERN.matcher(input).matches()) {
            return fieldName + " must contain only letters, digits, dash or underscore.";
        }
        if (existingIds != null && existingIds.contains(input)) {
            return fieldName + " must be unique; '" + input + "' is already used.";
        }
        return null;
    }

    public static String validatePositiveInt(String input, String fieldName) {
        try {
            int value = Integer.parseInt(input);
            if (value <= 0) {
                return fieldName + " must be greater than zero.";
            }
            return null;
        } catch (NumberFormatException e) {
            return fieldName + " must be a valid number.";
        }
    }

    public static String validatePositiveDouble(String input, String fieldName) {
        try {
            double value = Double.parseDouble(input);
            if (value <= 0) {
                return fieldName + " must be greater than zero.";
            }
            return null;
        } catch (NumberFormatException e) {
            return fieldName + " must be a valid decimal number.";
        }
    }

    public static String validatePhoneNumber(String input) {
        if (input == null || input.isBlank()) {
            return "Phone number cannot be empty.";
        }
        if (!PHONE_PATTERN.matcher(input).matches()) {
            return "Phone number must contain exactly 10 digits.";
        }
        return null;
    }

    public static String validateEmail(String input) {
        if (input == null || input.isBlank()) {
            return "Email cannot be empty.";
        }
        if (!EMAIL_PATTERN.matcher(input).matches()) {
            return "Email has an invalid format.";
        }
        return null;
    }

    public static String validateBusType(String input) {
        if (input == null || input.isBlank()) {
            return "Bus type cannot be empty.";
        }
        String normalized = input.trim().toLowerCase();
        switch (normalized) {
            case "city":
            case "express":
            case "luxury":
            case "school":
            case "tourist":
            case "electric":
                return null;
            default:
                return "Invalid bus type. Allowed types: City, Express, Luxury, School, Tourist, Electric.";
        }
    }
}
