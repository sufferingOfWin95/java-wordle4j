package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {
    private static WordleDictionary dictionary;

    @BeforeAll
    static void createDictionary() {
        dictionary = new WordleDictionary(List.of("герой", "гонец", "облет"));
    }

    @Test
    void shouldNormalizeUpperCaseSpacesAndYo() {
        assertEquals("елка", WordleDictionary.normalize("  ЁЛКА "));
    }

    @Test
    void shouldFindWordInDictionary() {
        assertTrue(dictionary.contains("герой"));
    }

    @Test
    void shouldNotFindMissingWord() {
        assertFalse(dictionary.contains("париж"));
    }

    @Test
    void shouldCompareExampleFromTask() {
        assertEquals("+^-^-", WordleDictionary.compare("гонец", "герой"));
    }

    @Test
    void shouldReturnAllPlusWhenWordsEqual() {
        assertEquals("+++++", WordleDictionary.compare("герой", "герой"));
    }
}
