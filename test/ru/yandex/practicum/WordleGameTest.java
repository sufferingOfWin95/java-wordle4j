package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleGameTest {
    private static WordleDictionary dictionary;
    private static PrintWriter log;
    private WordleGame game;

    @BeforeAll
    static void loadDictionary() {
        log = new PrintWriter(System.out, true);
        dictionary = new WordleDictionary(List.of("герой", "гонец", "ветер", "облет", "слово"));
    }

    @BeforeEach
    void newGame() {
        game = new WordleGame(dictionary, "герой", log);
    }

    @Test
    void shouldReturnHintForExampleFromTask() throws WordleGameException {
        assertEquals("+^-^-", game.makeMove("гонец"));
    }

    @Test
    void shouldThrowWhenWordNotInDictionary() {
        assertThrows(WordNotFoundInDictionary.class, () -> game.makeMove("париж"));
    }

    @Test
    void shouldMarkOnlyOneLetterWhenGuessHasDuplicates() throws WordleGameException {
        WordleGame other = new WordleGame(dictionary, "гонец", log);
        assertEquals("---+-", other.makeMove("ветер"));
    }

    @Test
    void shouldLoseAfterSixWrongMoves() throws WordleGameException {
        for (int i = 0; i < 6; i++) {
            game.makeMove("слово");
        }
        assertTrue(game.isOver());
        assertFalse(game.isWon());
    }

    @Test
    void shouldWinWhenInputHasUpperCaseAndSpaces() throws WordleGameException {
        game.makeMove(" ГеРоЙ ");
        assertTrue(game.isWon());
    }

    @Test
    void shouldNotSpendStepWhenWordIsInvalid() {
        assertThrows(InvalidWordException.class, () -> game.makeMove("hello"));
        assertEquals(6, game.getSteps());
    }

    @Test
    void shouldGiveHintMatchingPreviousMoves() throws WordleGameException {
        game.makeMove("гонец");
        String hint = game.getHint();

        assertEquals("+^-^-", WordleDictionary.compare("гонец", hint));
    }

    @Test
    void shouldRejectWordWithSpaceInside() {
        assertThrows(InvalidWordException.class, () -> game.makeMove("гер ой"));
    }

    @Test
    void shouldUseAllMovesForHint() throws WordleGameException {
        game.makeMove("слово");
        game.makeMove("гонец");

        String hint = game.getHint();

        assertEquals("герой", hint);
    }
}
