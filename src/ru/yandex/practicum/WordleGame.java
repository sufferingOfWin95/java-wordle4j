package ru.yandex.practicum;

import java.io.PrintWriter;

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

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this.dictionary = dictionary;
        this.answer = dictionary.getRandomWord();
        this.steps = MAX_STEPS;
        this.log = log;
    }

    public  WordleGame(WordleDictionary dictionary, String answer, PrintWriter log) {
        this.answer = answer;
        this.dictionary = dictionary;
        this.steps = MAX_STEPS;
        this.log = log;
    }

    public String checkWord(String guess) {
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
        log.println("Ход: " + word + " -> " + hint + ", осталось попыток: " + steps);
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
