package no.itszipzon.sportradar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.PrintStream;
import java.util.Scanner;

class GameUiTest {

  private GameUi gameUi;
  private ByteArrayOutputStream outputStream;
  private PrintStream originalOut;

  @BeforeEach
  void setUp() {
    gameUi = new GameUi();
    outputStream = new ByteArrayOutputStream();
    originalOut = System.out;
    System.setOut(new PrintStream(outputStream));
  }

  @AfterEach
  void tearDown() {
    System.setOut(originalOut);
  }

  @Test
  void testDisplayWelcome() {
    gameUi.displayWelcome();

    String output = outputStream.toString();
    assertTrue(output.contains("Welcome to Wordle!"));
    assertTrue(output.contains("Guess the 5-letter word"));
    assertTrue(output.contains("5 attempts"));
    assertTrue(output.contains("Green = correct letter and position"));
    assertTrue(output.contains("Yellow = correct letter, wrong position"));
    assertTrue(output.contains("White = letter not in word"));
  }

  @Test
  void testDisplayError() {
    String errorMessage = "Test error message";
    gameUi.displayError(errorMessage);

    String output = outputStream.toString();
    assertTrue(output.contains("Error: " + errorMessage));
  }

  @Test
  void testDisplayWin() {
    gameUi.displayWin();

    String output = outputStream.toString();
    assertTrue(output.contains("Congratulations! You guessed the word!"));
    assertTrue(output.contains(ConsoleColor.GREEN));
    assertTrue(output.contains(ConsoleColor.RESET));
  }

  @Test
  void testDisplayLoss() {
    String targetWord = "HELLO";
    gameUi.displayLoss(targetWord);

    String output = outputStream.toString();
    assertTrue(output.contains("Sorry, you've used all attempts"));
    assertTrue(output.contains("The word was: " + targetWord));
  }

  @Test
  void testGetGuessInput() {
    String input = "hello\n";
    Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));

    String result = gameUi.getGuessInput(scanner);

    assertEquals("HELLO", result);

    String output = outputStream.toString();
    assertTrue(output.contains("Enter your guess:"));
  }

  @Test
  void testGetGuessInputWithWhitespace() {
    String input = "  hello  \n";
    Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));

    String result = gameUi.getGuessInput(scanner);

    assertEquals("HELLO", result);
  }

  @Test
  void testDisplayGuessResultAllCorrect() {
    LetterResult[] letterResults = { LetterResult.CORRECT, LetterResult.CORRECT,
        LetterResult.CORRECT, LetterResult.CORRECT, LetterResult.CORRECT };
    GuessResult result = new GuessResult(letterResults, true, false, "HELLO", "HELLO");

    gameUi.displayGuessResult(result);

    String output = outputStream.toString();
    assertTrue(output.contains(ConsoleColor.GREEN));
    assertTrue(output.contains("H"));
    assertTrue(output.contains("E"));
    assertTrue(output.contains("L"));
    assertTrue(output.contains("O"));
  }

  @Test
  void testDisplayGuessResultMixed() {
    LetterResult[] letterResults = { LetterResult.CORRECT, LetterResult.PRESENT,
        LetterResult.ABSENT, LetterResult.CORRECT, LetterResult.PRESENT };
    GuessResult result = new GuessResult(letterResults, false, false, "HELLO", "WORLD");

    gameUi.displayGuessResult(result);

    String output = outputStream.toString();
    assertTrue(output.contains(ConsoleColor.GREEN)); // CORRECT
    assertTrue(output.contains(ConsoleColor.YELLOW)); // PRESENT
    assertTrue(output.contains(ConsoleColor.WHITE)); // ABSENT
    assertTrue(output.contains(ConsoleColor.RESET));
  }

  @Test
  void testDisplayGuessResultAllAbsent() {
    LetterResult[] letterResults = { LetterResult.ABSENT, LetterResult.ABSENT, LetterResult.ABSENT,
        LetterResult.ABSENT, LetterResult.ABSENT };
    GuessResult result = new GuessResult(letterResults, false, false, "HELLO", "TEAMS");

    gameUi.displayGuessResult(result);

    String output = outputStream.toString();
    assertTrue(output.contains(ConsoleColor.WHITE));
    assertTrue(output.contains(ConsoleColor.RESET));
    assertFalse(output.contains(ConsoleColor.GREEN));
    assertFalse(output.contains(ConsoleColor.YELLOW));
  }

  @Test
  void testDisplayErrorWithNullMessage() {
    gameUi.displayError(null);

    String output = outputStream.toString();
    assertTrue(output.contains("Error: null"));
  }

  @Test
  void testDisplayErrorWithEmptyMessage() {
    gameUi.displayError("");

    String output = outputStream.toString();
    assertTrue(output.contains("Error: "));
  }
}
