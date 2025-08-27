package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameConstantsTest {

  @Test
  void testWordLength() {
    assertEquals(5, GameConstants.WORD_LENGTH);
  }

  @Test
  void testMaxAttempts() {
    assertEquals(5, GameConstants.MAX_ATTEMPTS);
  }

  @Test
  void testWordsFile() {
    assertEquals("/words.txt", GameConstants.WORDS_FILE);
  }

  @Test
  void testColorConstants() {
    assertEquals("\u001B[0m", ConsoleColor.RESET);
    assertEquals("\u001B[32m", ConsoleColor.GREEN);
    assertEquals("\u001B[33m", ConsoleColor.YELLOW);
    assertEquals("\u001B[37m", ConsoleColor.WHITE);
  }

  @Test
  void testColorConstantsNotNull() {
    assertNotNull(ConsoleColor.RESET);
    assertNotNull(ConsoleColor.GREEN);
    assertNotNull(ConsoleColor.YELLOW);
    assertNotNull(ConsoleColor.WHITE);
  }

  @Test
  void testColorConstantsNotEmpty() {
    assertFalse(ConsoleColor.RESET.isEmpty());
    assertFalse(ConsoleColor.GREEN.isEmpty());
    assertFalse(ConsoleColor.YELLOW.isEmpty());
    assertFalse(ConsoleColor.WHITE.isEmpty());
  }

  @Test
  void testWordsFileNotNull() {
    assertNotNull(GameConstants.WORDS_FILE);
  }

  @Test
  void testPositiveValues() {
    assertTrue(GameConstants.WORD_LENGTH > 0);
    assertTrue(GameConstants.MAX_ATTEMPTS > 0);
  }
}
