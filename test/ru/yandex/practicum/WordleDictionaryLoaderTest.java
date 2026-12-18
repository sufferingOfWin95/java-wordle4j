package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryLoaderTest {
    private static WordleDictionaryLoader loader;

    @TempDir
    Path tempDir;

    @BeforeAll
    static void createLoader() {
        loader = new WordleDictionaryLoader(new PrintWriter(System.out, true));
    }

    private String createFile(String content) throws IOException {
        Path file = tempDir.resolve("words.txt");
        Files.writeString(file, content, StandardCharsets.UTF_8);
        return file.toString();
    }

    @Test
    void shouldThrowWhenDictionaryIsEmpty() throws IOException {
        String file = createFile("абажур\nля-ля\n");
        assertThrows(WordleProgramException.class, () -> loader.load(file));
    }

    @Test
    void shouldRemoveDuplicatesAndJunk() throws IOException, WordleProgramException {
        String file = createFile("Щётка\nщетка\nля-ля\nабажур\nгерой\n");
        WordleDictionary result = loader.load(file);
        assertEquals(2, result.size());
        assertTrue(result.contains("щетка"));
    }

    @Test
    void shouldThrowWhenFileNotFound() {
        assertThrows(IOException.class, () -> loader.load("нет_такого_файла.txt"));
    }
}
