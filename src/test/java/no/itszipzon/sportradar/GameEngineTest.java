package no.itszipzon.sportradar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

class GameEngineTest {

  private GameEngine gameEngine;
  private List<String> validWords;
  private String targetWord;

  @BeforeEach
  void setUp() {
    validWords = Arrays.asList("HELLO", "WORLD", "TESTS", "GAMES", "WORDS", "WELLS");
    targetWord = "HELLO";
    gameEngine = new GameEngine(targetWord, validWords, true);
  }

  @Test
  void testCorrectGuess() {
    GuessResult result = gameEngine.processGuess("HELLO");

    assertTrue(result.isValid());
    assertTrue(result.isGameWon());
    assertFalse(result.isGameOver());
    assertEquals("HELLO", result.getTargetWord());
    assertEquals("HELLO", result.getGuess());

    LetterResult[] letterResults = result.getLetterResults();
    for (LetterResult letterResult : letterResults) {
      assertEquals(LetterResult.CORRECT, letterResult);
    }
  }

  @Test
  void testIncorrectGuess() {
    GuessResult result = gameEngine.processGuess("WORLD");

    assertTrue(result.isValid());
    assertFalse(result.isGameWon());
    assertFalse(result.isGameOver());
    assertEquals("HELLO", result.getTargetWord());
    assertEquals("WORLD", result.getGuess());

    LetterResult[] letterResults = result.getLetterResults();
    assertEquals(LetterResult.ABSENT, letterResults[0]); // W
    assertEquals(LetterResult.PRESENT, letterResults[1]); // O
    assertEquals(LetterResult.ABSENT, letterResults[2]); // R
    assertEquals(LetterResult.CORRECT, letterResults[3]); // L
    assertEquals(LetterResult.ABSENT, letterResults[4]); // D
  }

  @Test
  void testPartialMatch() {
    GuessResult result = gameEngine.processGuess("WELLS");

    assertTrue(result.isValid());
    assertFalse(result.isGameWon());

    LetterResult[] letterResults = result.getLetterResults();
    assertEquals(LetterResult.ABSENT, letterResults[0]); // W
    assertEquals(LetterResult.CORRECT, letterResults[1]); // E
    assertEquals(LetterResult.CORRECT, letterResults[2]); // L
    assertEquals(LetterResult.CORRECT, letterResults[3]); // L
    assertEquals(LetterResult.ABSENT, letterResults[4]); // S
  }

  @Test
  void testInvalidGuessInStrictMode() {
    GuessResult result = gameEngine.processGuess("ABCDE");

    assertFalse(result.isValid());
    assertNotNull(result.getErrorMessage());
    assertTrue(result.getErrorMessage().contains("Word does not exist in the list"));
  }

  @Test
  void testNonStrictMode() {
    GameEngine nonStrictEngine = new GameEngine(targetWord, validWords, false);
    GuessResult result = nonStrictEngine.processGuess("ABCDE");

    assertTrue(result.isValid());
    assertFalse(result.isGameWon());
  }

  @Test
  void testInvalidLength() {
    GuessResult result = gameEngine.processGuess("HI");

    assertFalse(result.isValid());
    assertNotNull(result.getErrorMessage());
  }

  @Test
  void testNullGuess() {
    GuessResult result = gameEngine.processGuess(null);

    assertFalse(result.isValid());
    assertNotNull(result.getErrorMessage());
  }

  @Test
  void testLowercaseGuess() {
    GuessResult result = gameEngine.processGuess("hello");

    assertFalse(result.isValid());
    assertNotNull(result.getErrorMessage());
  }

  @Test
  void testGameOverAfterMaxAttempts() {
    for (int i = 0; i < 4; i++) {
      GuessResult result = gameEngine.processGuess("WORLD");
      assertFalse(result.isGameOver());
    }

    GuessResult result = gameEngine.processGuess("WORLD");
    assertTrue(result.isGameOver());
    assertFalse(result.isGameWon());
  }

  @Test
  void testDuplicateLettersInGuess() {
    GuessResult result = gameEngine.processGuess("TESTS");

    assertTrue(result.isValid());
    LetterResult[] letterResults = result.getLetterResults();
    assertEquals(LetterResult.ABSENT, letterResults[0]); // T
    assertEquals(LetterResult.CORRECT, letterResults[1]); // E
    assertEquals(LetterResult.ABSENT, letterResults[2]); // S
    assertEquals(LetterResult.ABSENT, letterResults[3]); // T
    assertEquals(LetterResult.ABSENT, letterResults[4]); // S
  }

  @Test
  void testDuplicateLettersInTarget() {
    GameEngine engineWithDuplicates = new GameEngine("LLAMA", validWords, false);
    GuessResult result = engineWithDuplicates.processGuess("HELLO");

    assertTrue(result.isValid());
    LetterResult[] letterResults = result.getLetterResults();
    assertEquals(LetterResult.ABSENT, letterResults[0]); // H
    assertEquals(LetterResult.ABSENT, letterResults[1]); // E
    assertEquals(LetterResult.PRESENT, letterResults[2]); // L
    assertEquals(LetterResult.PRESENT, letterResults[3]); // L
    assertEquals(LetterResult.ABSENT, letterResults[4]); // O
  }
}
