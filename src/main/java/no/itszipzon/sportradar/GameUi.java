package no.itszipzon.sportradar;

import java.util.Scanner;

/**
 * Game User Interface
 */
public class GameUi {

  /**
   * Displays a welcome message to the player.
   */
  public void displayWelcome() {
    System.out.println("Welcome to Wordle!");
    System.out
        .println("Guess the 5-letter word. You have " + GameConstants.MAX_ATTEMPTS + " attempts.");
    System.out.println("Green = correct letter and position");
    System.out.println("Yellow = correct letter, wrong position");
    System.out.println("White = letter not in word\n");
  }

  /**
   * Gets the user's guess input.
   *
   * @param scanner The scanner to read user input.
   * @return The user's guess.
   */
  public String getGuessInput(Scanner scanner) {
    System.out.print("Enter your guess: ");
    return scanner.nextLine().trim().toUpperCase();
  }

  /**
   * Displays an error message to the user.
   *
   * @param errorMessage The error message to display.
   */
  public void displayError(String errorMessage) {
    System.out.println("Error: " + errorMessage);
  }

  /**
   * Displays the result of the user's guess.
   *
   * @param result The result of the guess.
   */
  public void displayGuessResult(GuessResult result) {
    LetterResult[] letterResults = result.getLetterResults();
    String guess = result.getGuess();

    for (int i = 0; i < letterResults.length; i++) {
      String color = getColorCode(letterResults[i]);
      char letter = guess.charAt(i);
      System.out.print(color + letter + ConsoleColor.RESET + " ");
    }
    System.out.println();
  }

  /**
   * Displays a winning message to the user.
   */
  public void displayWin() {
    System.out.println(
        ConsoleColor.GREEN + "Congratulations! You guessed the word!" + ConsoleColor.RESET);
  }

  /**
   * Displays a losing message to the user.
   *
   * @param targetWord The word that was not guessed.
   */
  public void displayLoss(String targetWord) {
    System.out.println("Sorry, you've used all attempts. The word was: " + targetWord);
  }

  /**
   * Gets the color code for a letter's result.
   *
   * @param result The result of the letter.
   * @return The color code as a string.
   */
  private String getColorCode(LetterResult result) {
    switch (result) {
    case CORRECT:
      return ConsoleColor.GREEN;
    case PRESENT:
      return ConsoleColor.YELLOW;
    case ABSENT:
    default:
      return ConsoleColor.WHITE;
    }
  }
}