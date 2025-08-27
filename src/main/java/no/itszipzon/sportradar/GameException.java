package no.itszipzon.sportradar;

/**
 * GameException
 *
 * Custom exception class for handling game-related errors.
 */
public class GameException extends Exception {
  public GameException(String message) {
    super(message);
  }

  public GameException(String message, Throwable cause) {
    super(message, cause);
  }
}