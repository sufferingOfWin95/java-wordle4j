package ru.yandex.practicum;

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

    private String answer;

    private int steps;

    private WordleDictionary dictionary;

    private static final int MAX_STEPS = 6;

    public WordleGame(WordleDictionary dictionary) {
        this.dictionary = dictionary;
        this.answer = dictionary.getRandomWord();
        this.steps = MAX_STEPS;
    }

    public  WordleGame(WordleDictionary dictionary, String answer) {
        this.answer = answer;
        this.dictionary = dictionary;
        this.steps = MAX_STEPS;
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
}
