package ru.yandex.practicum;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Wordle {
    public static void main(String[] args) {
        try (PrintWriter log = new PrintWriter(new FileWriter("wordle.log", StandardCharsets.UTF_8))) {
            try {
                WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
                WordleDictionary dictionary = loader.load("words_ru.txt");
                log.println("Загружено слов: " + dictionary.size());

                WordleGame game = new WordleGame(dictionary, log);
                log.println("Загадано: " + game.getAnswer());

                Scanner scanner = new Scanner(System.in);
                while (!game.isOver()) {
                    System.out.print("> ");
                    if (!scanner.hasNextLine()) {
                        System.out.println("Ввод закрыт");
                        break;
                    }
                    String input = scanner.nextLine();
                    if (input.isBlank()) {
                        input = game.getHint();
                        System.out.println(input);
                    }
                    try {
                        String hint = game.makeMove(input);
                        System.out.println("> " + hint);
                        System.out.println("Осталось попыток: " + game.getSteps());
                    } catch (WordleGameException e) {
                        System.out.println(e.getMessage());
                    }
                }

                if (game.isWon()) {
                    System.out.println("Победа!");
                } else if (game.isOver()) {
                    System.out.println("Попытки кончились :(");
                }
                System.out.println("Загаданное слово: " + game.getAnswer());

            } catch (Exception e) {
                e.printStackTrace(log);
                System.out.println("Что-то пошло не так, подробности в wordle.log");
            }
        } catch (IOException e) {
            System.out.println("Не удалось создать лог-файл");
        }
    }
}
