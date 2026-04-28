package ru.university.textbot.processor;

import java.util.Set;

public class TextProcessor {
    private static final Set<Character> VOWELS = Set.of(
            'a', 'e', 'i', 'o', 'u', 'y',
            'A', 'E', 'I', 'O', 'U', 'Y',
            'а', 'е', 'ё', 'и', 'о', 'у', 'ы', 'э', 'ю', 'я',
            'А', 'Е', 'Ё', 'И', 'О', 'У', 'Ы', 'Э', 'Ю', 'Я'
    );

    public static String removeVowels(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (!VOWELS.contains(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }
}