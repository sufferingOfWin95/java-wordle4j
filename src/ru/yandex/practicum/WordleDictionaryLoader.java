package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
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
                String word = WordleDictionary.normalize(line);        // trim + нижний регистр + ё→е
                if (word.length() == WordleDictionary.WORD_LENGTH && word.matches("[а-я]+")){                  // 5 букв И только русские буквы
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
