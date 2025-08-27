package no.itszipzon.sportradar;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try {
      List<String> words = WordLoader.loadWords(GameConstants.WORDS_FILE);
      String targetWord = getRandomWord(words);

      GameEngine gameEngine = new GameEngine(targetWord, words, GameConstants.STRICT_MODE);
      GameUi gameUI = new GameUi();

      playGame(gameEngine, gameUI);

    } catch (GameException e) {
      System.err.println("Error starting game: " + e.getMessage());
    }
  }

  /**
   * Plays the Wordle game.
   *
   * @param gameEngine The game engine to process guesses.
   * @param gameUI     The user interface for displaying information.
   */
  private static void playGame(GameEngine gameEngine, GameUi gameUI) {
    Scanner scanner = new Scanner(System.in);
    gameUI.displayWelcome();

    while (true) {
      String userInput = gameUI.getGuessInput(scanner);
      GuessResult result = gameEngine.processGuess(userInput);

      if (!result.isValid()) {
        gameUI.displayError(result.getErrorMessage());
        continue;
      }

      gameUI.displayGuessResult(result);

      if (result.isGameWon()) {
        gameUI.displayWin();
        break;
      }

      if (result.isGameOver()) {
        gameUI.displayLoss(result.getTargetWord());
        break;
      }
    }

    scanner.close();
  }

  /**
   * Select a random word from the list of words.
   *
   * @param words The list of words to choose from.
   * @return A random word from the list.
   */
  private static String getRandomWord(List<String> words) {
    Random random = new Random();
    return words.get(random.nextInt(words.size()));
  }
}