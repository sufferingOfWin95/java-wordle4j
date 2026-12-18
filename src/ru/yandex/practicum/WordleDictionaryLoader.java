package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class WordleDictionaryLoader {
    private final PrintWriter log;

    public WordleDictionaryLoader(PrintWriter log) {
        this.log = log;
    }

    public WordleDictionary load(String fileName) throws IOException, WordleProgramException {
        Set<String> words = new LinkedHashSet<>();
        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String word = WordleDictionary.normalize(line);
                if (word.length() == WordleDictionary.WORD_LENGTH && word.matches("[а-я]+")) {
                    words.add(word);
                }
            }
        }

        log.println("Прочитан файл " + fileName + ", подходящих слов: " + words.size());
        if (words.isEmpty()) {
            throw new WordleProgramException("Словарь пуст: " + fileName);
        }
        return new WordleDictionary(new ArrayList<>(words));
    }
}
