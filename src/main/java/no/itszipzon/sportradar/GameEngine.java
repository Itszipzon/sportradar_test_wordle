package no.itszipzon.sportradar;

import java.util.List;

/**
 * The GameEngine class is responsible for managing the game state, processing
 * user guesses, and providing feedback on the game's progress.
 */
public class GameEngine {
  private final String targetWord;
  private final List<String> validWords;
  private final boolean strictMode;
  private int attempts = 0;
  private boolean gameWon = false;

  /**
   * Constructs a new GameEngine.
   *
   * @param targetWord The word to guess.
   * @param validWords The list of valid words.
   * @param strictMode Whether to enforce strict mode.
   */
  public GameEngine(String targetWord, List<String> validWords, boolean strictMode) {
    this.targetWord = targetWord;
    this.validWords = validWords;
    this.strictMode = strictMode;
  }

  /**
   * Processes a user's guess.
   *
   * @param guess The user's guess.
   * @return The result of the guess.
   */
  public GuessResult processGuess(String guess) {
    GuessValidator validator = validGuessMessage(guess);
    if (!validator.isValid()) {
      return GuessResult.invalid(validator.getMessage());
    }

    attempts++;
    LetterResult[] results = evaluateGuess(guess);
    gameWon = guess.equals(targetWord);

    return new GuessResult(results, gameWon, attempts >= GameConstants.MAX_ATTEMPTS, targetWord,
        guess);
  }

  /**
   * Validates the user's guess.
   *
   * @param guess The user's guess.
   * @return An error message if the guess is invalid, or an empty string if
   *         valid.
   */
  private GuessValidator validGuessMessage(String guess) {
    if (guess == null || (guess.length() != 5 && !guess.matches("[A-Z]{5}"))) {
      return new GuessValidator("Word must be exactly 5 letters.", false);
    } else if (strictMode && !validWords.contains(guess)) {
      return new GuessValidator(
          "Word does not exist in the list. Turn off strict mode to allow any 5-letter word.",
          false);
    } else {
      return new GuessValidator("", true);
    }
  }

  /**
   * Evaluates the user's guess against the target word.
   *
   * @param guess The user's guess.
   * @return An array of LetterResult indicating the result of each letter in the
   *         guess.
   */
  private LetterResult[] evaluateGuess(String guess) {
    LetterResult[] results = new LetterResult[GameConstants.WORD_LENGTH];
    char[] targetChars = targetWord.toCharArray();
    char[] guessChars = guess.toCharArray();
    boolean[] targetUsed = new boolean[GameConstants.WORD_LENGTH];

    for (int i = 0; i < GameConstants.WORD_LENGTH; i++) {
      if (guessChars[i] == targetChars[i]) {
        results[i] = LetterResult.CORRECT;
        targetUsed[i] = true;
      }
    }

    for (int i = 0; i < GameConstants.WORD_LENGTH; i++) {
      if (results[i] == null) {
        boolean found = false;
        for (int j = 0; j < GameConstants.WORD_LENGTH; j++) {
          if (!targetUsed[j] && guessChars[i] == targetChars[j]) {
            results[i] = LetterResult.PRESENT;
            targetUsed[j] = true;
            found = true;
            break;
          }
        }
        if (!found) {
          results[i] = LetterResult.ABSENT;
        }
      }
    }

    return results;
  }
}
