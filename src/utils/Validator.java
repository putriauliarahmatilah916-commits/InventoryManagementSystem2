package utils;

public class Validator {

    // cek string kosong
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " tidak boleh kosong");
        }
    }

    // cek angka harus positif
    public static void validatePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " harus lebih dari 0");
        }
    }

    // cek angka tidak boleh negatif (boleh 0)
    public static void validateNotNegative(int value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " tidak boleh negatif");
        }
    }
}