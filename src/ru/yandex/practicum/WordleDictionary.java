package ru.yandex.practicum;

import java.util.List;
import java.util.Random;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {

    private final List<String> words;
    private final Random random = new Random();

    public static final int WORD_LENGTH = 5;

    public WordleDictionary(List<String> words) {
        this.words = words;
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
        int len = WordleDictionary.WORD_LENGTH;
        StringBuilder result = new StringBuilder("-".repeat(len)); // сразу "-----"
        boolean[] used = new boolean[len];                          // все false

        // 1-й проход: только плюсы
        for (int i = 0; i < len; i++) {
            if (answer.charAt(i) == guess.charAt(i)) {
                result.setCharAt(i, '+');
                used[i] = true;
            }
        }

        // 2-й проход: стрелки
        for (int i = 0; i < len; i++) {
            if (result.charAt(i) == '+') {
                continue;                    // эта позиция уже готова
            }
            char letter = guess.charAt(i);
            for (int j = 0; j < len; j++) {  // ищем такую же букву в ответе
                if (answer.charAt(j) == letter && !used[j]) {            // буква совпала И она ещё не потрачена
                    result.setCharAt(i, '^');
                    used[j] = true;
                    break;                   // нашли — дальше не ищем
                }
            }
        }
        return result.toString();
    }
}