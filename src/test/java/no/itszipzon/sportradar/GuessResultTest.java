package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GuessResultTest {

  @Test
  void testValidGuessResult() {
    LetterResult[] letterResults = { LetterResult.CORRECT, LetterResult.PRESENT,
        LetterResult.ABSENT, LetterResult.CORRECT, LetterResult.PRESENT };

    GuessResult result = new GuessResult(letterResults, false, false, "HELLO", "WORLD");

    assertTrue(result.isValid());
    assertFalse(result.isGameWon());
    assertFalse(result.isGameOver());
    assertEquals("HELLO", result.getTargetWord());
    assertEquals("WORLD", result.getGuess());
    assertArrayEquals(letterResults, result.getLetterResults());
    assertNull(result.getErrorMessage());
  }

  @Test
  void testWinningGuessResult() {
    LetterResult[] letterResults = { LetterResult.CORRECT, LetterResult.CORRECT,
        LetterResult.CORRECT, LetterResult.CORRECT, LetterResult.CORRECT };

    GuessResult result = new GuessResult(letterResults, true, false, "HELLO", "HELLO");

    assertTrue(result.isValid());
    assertTrue(result.isGameWon());
    assertFalse(result.isGameOver());
    assertEquals("HELLO", result.getTargetWord());
    assertEquals("HELLO", result.getGuess());
    assertArrayEquals(letterResults, result.getLetterResults());
    assertNull(result.getErrorMessage());
  }

  @Test
  void testGameOverResult() {
    LetterResult[] letterResults = { LetterResult.ABSENT, LetterResult.ABSENT, LetterResult.ABSENT,
        LetterResult.ABSENT, LetterResult.ABSENT };

    GuessResult result = new GuessResult(letterResults, false, true, "HELLO", "WORLD");

    assertTrue(result.isValid());
    assertFalse(result.isGameWon());
    assertTrue(result.isGameOver());
    assertEquals("HELLO", result.getTargetWord());
    assertEquals("WORLD", result.getGuess());
    assertArrayEquals(letterResults, result.getLetterResults());
    assertNull(result.getErrorMessage());
  }

  @Test
  void testInvalidGuessResult() {
    String errorMessage = "Invalid word";
    GuessResult result = GuessResult.invalid(errorMessage);

    assertFalse(result.isValid());
    assertFalse(result.isGameWon());
    assertFalse(result.isGameOver());
    assertNull(result.getTargetWord());
    assertNull(result.getGuess());
    assertNull(result.getLetterResults());
    assertEquals(errorMessage, result.getErrorMessage());
  }

  @Test
  void testInvalidGuessResultWithNullMessage() {
    GuessResult result = GuessResult.invalid(null);

    assertFalse(result.isValid());
    assertNull(result.getErrorMessage());
  }

  @Test
  void testInvalidGuessResultWithEmptyMessage() {
    String errorMessage = "";
    GuessResult result = GuessResult.invalid(errorMessage);

    assertFalse(result.isValid());
    assertEquals(errorMessage, result.getErrorMessage());
  }
}
