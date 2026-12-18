package ru.yandex.practicum;

import java.util.List;
import java.util.Random;

public class WordleDictionary {
    private final List<String> words;
    private final Random random = new Random();

    public static final int WORD_LENGTH = 5;

    public WordleDictionary(List<String> words) {
        this.words = List.copyOf(words);
    }

    public int size() {
        return words.size();
    }

    public boolean contains(String word) {
        return words.contains(word);
    }

    public String getRandomWord() {
        int index = random.nextInt(words.size());
        return words.get(index);
    }

    public List<String> getWords() {
        return words;
    }

    public static String normalize(String word) {
        return word.trim().toLowerCase().replace("ё", "е");
    }

    public static String compare(String guess, String answer) {
        int len = WORD_LENGTH;
        StringBuilder result = new StringBuilder("-".repeat(len));
        boolean[] used = new boolean[len];

        for (int i = 0; i < len; i++) {
            if (answer.charAt(i) == guess.charAt(i)) {
                result.setCharAt(i, '+');
                used[i] = true;
            }
        }

        for (int i = 0; i < len; i++) {
            if (result.charAt(i) == '+') {
                continue;
            }
            char letter = guess.charAt(i);
            for (int j = 0; j < len; j++) {
                if (answer.charAt(j) == letter && !used[j]) {
                    result.setCharAt(i, '^');
                    used[j] = true;
                    break;
                }
            }
        }
        return result.toString();
    }
}
