package no.itszipzon.sportradar;

/**
 * Represents the result of a user's guess.
 */
public class GuessResult {
  private final LetterResult[] letterResults;
  private final boolean gameWon;
  private final boolean gameOver;
  private final String targetWord;
  private final boolean valid;
  private final String errorMessage;
  private final String guess;

  /**
   * Constructs a new GuessResult.
   *
   * @param letterResults The results for each letter in the guess.
   * @param gameWon       Whether the game was won.
   * @param gameOver      Whether the game is over.
   * @param targetWord    The word to guess.
   * @param guess         The user's guess.
   */
  public GuessResult(LetterResult[] letterResults, boolean gameWon, boolean gameOver,
      String targetWord, String guess) {
    this.letterResults = letterResults;
    this.gameWon = gameWon;
    this.gameOver = gameOver;
    this.targetWord = targetWord;
    this.valid = true;
    this.errorMessage = null;
    this.guess = guess;
  }

  private GuessResult(String errorMessage) {
    this.letterResults = null;
    this.gameWon = false;
    this.gameOver = false;
    this.targetWord = null;
    this.valid = false;
    this.errorMessage = errorMessage;
    this.guess = null;
  }

  /**
   * Creates an invalid GuessResult.
   *
   * @param errorMessage The error message for the invalid result.
   * @return A new invalid GuessResult.
   */
  public static GuessResult invalid(String errorMessage) {
    return new GuessResult(errorMessage);
  }

  /**
   * Gets the user's guess.
   *
   * @return The user's guess.
   */
  public String getGuess() {
    return guess;
  }

  /**
   * Checks if the guess result is valid.
   *
   * @return True if the guess result is valid, false otherwise.
   */
  public boolean isValid() {
    return valid;
  }

  /**
   * Gets the results for each letter in the guess.
   *
   * @return The letter results.
   */
  public LetterResult[] getLetterResults() {
    return letterResults;
  }

  /**
   * Checks if the game was won.
   *
   * @return True if the game was won, false otherwise.
   */
  public boolean isGameWon() {
    return gameWon;
  }

  /**
   * Checks if the game is over.
   *
   * @return True if the game is over, false otherwise.
   */
  public boolean isGameOver() {
    return gameOver;
  }

  /**
   * Gets the target word.
   *
   * @return The target word.
   */
  public String getTargetWord() {
    return targetWord;
  }

  /**
   * Gets the error message for the invalid result.
   *
   * @return The error message.
   */
  public String getErrorMessage() {
    return errorMessage;
  }
}