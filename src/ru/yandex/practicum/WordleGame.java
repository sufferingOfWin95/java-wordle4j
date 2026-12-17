package ru.yandex.practicum;

import javax.swing.*;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Random;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {

    private final PrintWriter log;

    private String answer;

    private int steps;

    private WordleDictionary dictionary;

    private static final int MAX_STEPS = 6;

    private boolean won = false;

    private List<String> candidates;

    private final Random random = new Random();

    private final Set<String> suggested = new HashSet<>();

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this(dictionary, dictionary.getRandomWord(), log);
    }

    public  WordleGame(WordleDictionary dictionary, String answer, PrintWriter log) {
        this.answer = answer;
        this.dictionary = dictionary;
        this.steps = MAX_STEPS;
        this.log = log;
        this.candidates = new ArrayList<>(dictionary.getWords());
    }

    public String checkWord(String guess) {
        return WordleDictionary.compare(guess, answer);
    }

    public String makeMove(String input) throws WordleGameException {
        if (isOver()) {
            throw new IllegalStateException("Игра уже закончена");
        }
        String word = WordleDictionary.normalize(input);

        if (word.length() != WordleDictionary.WORD_LENGTH || !word.matches("[а-я]+")) {                       // длина не та ИЛИ не только [а-я]
            throw new InvalidWordException("Нужно слово из 5 русских букв");
        }
        if (!dictionary.contains(word)) {                       // слова нет в словаре
            throw new WordNotFoundInDictionary("Такого слова нет в словаре");
        }

        steps--;
        if (word.equals(answer)) {                       // угадал
            won = true;
        }

        String hint = checkWord(word);

        List<String> filtered = new ArrayList<>();
        for (String candidate : candidates) {
            if (WordleDictionary.compare(word, candidate).equals(hint)) {                         // compare(word, candidate) даёт такой же hint
                filtered.add(candidate);
            }
        }
        candidates = filtered;
        log.println("Кандидатов осталось: " + candidates.size());

        log.println("Ход: " + word + " -> " + hint + ", осталось попыток: " + steps);
        return hint;
    }

    public String getHint() {
        List<String> fresh = new ArrayList<>();
        for (String c : candidates) {
            if (!suggested.contains(c)) fresh.add(c);          // ещё не подсказывали
        }
        List<String> pool = fresh.isEmpty() ? candidates : fresh;  // если всё уже было — разрешаем повтор
        String hint = pool.get(random.nextInt(pool.size()));
        suggested.add(hint);
        return hint;
    }

    public boolean isWon() {
        return won;
    }

    public boolean isOver() {
        return won || steps == 0;
    }

    public int getSteps() {
        return steps;
    }

    public String getAnswer() {
        return answer;
    }
}
