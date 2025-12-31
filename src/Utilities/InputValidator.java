package Utilities;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputValidator {
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.(com|fr|en)$";
    private static final String ALPHA_CHAR_WORD = "^[A-Za-z ]+$";
    private static final String ALPHA_NUMERIC_WORD = "^[A-Za-z0-9 ]+$";
    private static final String ADDRESS_REGEX = "^[A-Za-z0-9 ,.]+$";
    private static final String PASSWORD_REGEX = "^.{6,15}$";

    public static boolean isValidEmail(String email) {
        Pattern pattern = Pattern.compile(EMAIL_REGEX);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public static boolean isAlphaCharWord(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(ALPHA_CHAR_WORD);
        Matcher matcher = pattern.matcher(word);
        return matcher.matches();
    }

    public static boolean isAlphaNumericCharWord(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(ALPHA_NUMERIC_WORD);
        Matcher matcher = pattern.matcher(word);
        return matcher.matches();
    }

    public static boolean isValidAddress(String address) {
        if (address == null || address.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(ADDRESS_REGEX);
        Matcher matcher = pattern.matcher(address);
        return matcher.matches();
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile(PASSWORD_REGEX);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

    public static boolean isValidStock(int stock) {
        return  (stock > 0 && stock <= 1000000000);
    }

    public static boolean isValidPrixRevient(double prixRevient) {
        return (prixRevient > 0.0d && prixRevient < 1000000000.0d);
    }
}
