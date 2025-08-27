package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class WordLoaderTest {

  @Test
  void testLoadWordsFromValidFile() throws GameException {
    List<String> words = WordLoader.loadWords(GameConstants.WORDS_FILE);

    assertNotNull(words);
    assertFalse(words.isEmpty());

    for (String word : words) {
      assertEquals(5, word.length());
      assertEquals(word.toUpperCase(), word);
      assertTrue(word.matches("[A-Z]{5}"));
    }
  }

  @Test
  void testLoadWordsFromNonExistentFile() {
    assertThrows(GameException.class, () -> {
      WordLoader.loadWords("/nonexistent.txt");
    });
  }

  @Test
  void testLoadWordsWithNullPath() {
    assertThrows(NullPointerException.class, () -> {
      WordLoader.loadWords(null);
    });
  }

  @Test
  void testLoadWordsWithEmptyPath() {
    assertThrows(GameException.class, () -> {
      WordLoader.loadWords("");
    });
  }

  @Test
  void testGameExceptionMessageForNonExistentFile() {
    GameException exception = assertThrows(GameException.class, () -> {
      WordLoader.loadWords("/nonexistent.txt");
    });

    assertTrue(exception.getMessage().contains("Words file not found"));
    assertTrue(exception.getMessage().contains("/nonexistent.txt"));
  }

  @Test
  void testWordFormatValidation() throws GameException {
    List<String> words = WordLoader.loadWords(GameConstants.WORDS_FILE);

    for (String word : words) {
      assertEquals(GameConstants.WORD_LENGTH, word.length());

      assertEquals(word, word.toUpperCase());

      assertTrue(word.matches("[A-Z]+"));

      assertEquals(word, word.trim());
    }
  }

  @Test
  void testLoadWordsReturnsList() throws GameException {
    List<String> words = WordLoader.loadWords(GameConstants.WORDS_FILE);

    assertNotNull(words);
    assertTrue(words instanceof List);
  }

  @Test
  void testWordListNotEmpty() throws GameException {
    List<String> words = WordLoader.loadWords(GameConstants.WORDS_FILE);

    assertFalse(words.isEmpty());
    assertTrue(words.size() > 0);
  }
}
