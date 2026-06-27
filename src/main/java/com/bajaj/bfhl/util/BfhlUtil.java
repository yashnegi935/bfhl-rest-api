package com.bajaj.bfhl.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public final class BfhlUtil {

    private BfhlUtil() {
        // Prevent instantiation
    }

    public static final Pattern NUMERIC_PATTERN = Pattern.compile("^-?\\d+$");
    public static final Pattern ALPHABET_PATTERN = Pattern.compile("^[a-zA-Z]+$");

    public static boolean isNumeric(String s) {
        return s != null && NUMERIC_PATTERN.matcher(s.trim()).matches();
    }

    public static boolean isAlphabetic(String s) {
        return s != null && ALPHABET_PATTERN.matcher(s.trim()).matches();
    }

    public static String computeConcatString(List<Character> chars) {
        if (chars == null || chars.isEmpty()) {
            return "";
        }

        List<Character> reversed = new ArrayList<>(chars);
        Collections.reverse(reversed);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < reversed.size(); i++) {
            char c = reversed.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }
}
