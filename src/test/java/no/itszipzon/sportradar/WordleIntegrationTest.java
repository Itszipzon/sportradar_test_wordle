package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WordleIntegrationTest {

  @Test
  void testCompleteGameFlow() throws GameException {
    var words = WordLoader.loadWords(GameConstants.WORDS_FILE);
    assertNotNull(words);
    assertFalse(words.isEmpty());

    String targetWord = words.get(0);
    GameEngine gameEngine = new GameEngine(targetWord, words, true);
    GameUi gameUi = new GameUi();

    GuessResult result = gameEngine.processGuess(targetWord);
    assertTrue(result.isValid());
    assertTrue(result.isGameWon());
    assertFalse(result.isGameOver());

    assertDoesNotThrow(() -> {
      gameUi.displayWelcome();
      gameUi.displayGuessResult(result);
      gameUi.displayWin();
    });
  }

  @Test
  void testGameLossScenario() throws GameException {
    var words = WordLoader.loadWords(GameConstants.WORDS_FILE);
    String targetWord = words.get(0);
    GameEngine gameEngine = new GameEngine(targetWord, words, false);
    GameUi gameUi = new GameUi();

    String incorrectGuess = "ZZZZZ";
    GuessResult finalResult = null;

    for (int i = 0; i < GameConstants.MAX_ATTEMPTS; i++) {
      finalResult = gameEngine.processGuess(incorrectGuess);
      assertTrue(finalResult.isValid());
    }

    assertNotNull(finalResult);
    assertTrue(finalResult.isGameOver());
    assertFalse(finalResult.isGameWon());

    final GuessResult resultForLambda = finalResult;
    assertDoesNotThrow(() -> {
      gameUi.displayLoss(resultForLambda.getTargetWord());
    });
  }

  @Test
  void testInvalidWordHandling() throws GameException {
    var words = WordLoader.loadWords(GameConstants.WORDS_FILE);
    String targetWord = words.get(0);
    GameEngine gameEngine = new GameEngine(targetWord, words, true);
    GameUi gameUi = new GameUi();

    GuessResult result = gameEngine.processGuess("ZZZZZ");
    assertFalse(result.isValid());
    assertNotNull(result.getErrorMessage());

    assertDoesNotThrow(() -> {
      gameUi.displayError(result.getErrorMessage());
    });
  }
}
