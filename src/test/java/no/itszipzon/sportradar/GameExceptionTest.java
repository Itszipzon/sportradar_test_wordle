package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameExceptionTest {

  @Test
  void testGameExceptionWithMessage() {
    String message = "Test error message";
    GameException exception = new GameException(message);

    assertEquals(message, exception.getMessage());
    assertNull(exception.getCause());
  }

  @Test
  void testGameExceptionWithMessageAndCause() {
    String message = "Test error message";
    Throwable cause = new RuntimeException("Root cause");
    GameException exception = new GameException(message, cause);

    assertEquals(message, exception.getMessage());
    assertEquals(cause, exception.getCause());
  }

  @Test
  void testGameExceptionWithNullMessage() {
    GameException exception = new GameException(null);

    assertNull(exception.getMessage());
    assertNull(exception.getCause());
  }

  @Test
  void testGameExceptionWithEmptyMessage() {
    String message = "";
    GameException exception = new GameException(message);

    assertEquals(message, exception.getMessage());
    assertNull(exception.getCause());
  }

  @Test
  void testGameExceptionWithNullCause() {
    String message = "Test message";
    GameException exception = new GameException(message, null);

    assertEquals(message, exception.getMessage());
    assertNull(exception.getCause());
  }

  @Test
  void testGameExceptionIsException() {
    GameException exception = new GameException("Test");
    assertTrue(exception instanceof Exception);
  }

  @Test
  void testGameExceptionInheritance() {
    GameException exception = new GameException("Test");
    assertTrue(exception instanceof Throwable);
  }
}
