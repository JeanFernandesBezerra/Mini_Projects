package tech_event;

public class PersonValidator {

    public static void validateCpf(String cpf) {
        if (cpf == null || !cpf.matches("\\d+") || cpf.length() != 11) {
            throw new InvalidRegistrationDataException("Invalid CPF: must contain exactly 11 digits.");
        }
    }

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidRegistrationDataException("Invalid name: cannot be empty.");
        }
        if (!name.matches("[a-zA-ZÀ-ÿ\\s]+")) {
            throw new InvalidRegistrationDataException("Invalid name: must contain only letters.");
        }
    }

    public static void validateEmail(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new InvalidRegistrationDataException("Invalid email format.");
        }
    }
}
