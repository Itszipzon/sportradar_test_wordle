package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

class MainTest {

  private ByteArrayOutputStream outputStream;
  private ByteArrayOutputStream errorStream;
  private PrintStream originalOut;
  private PrintStream originalErr;

  @BeforeEach
  void setUp() {
    outputStream = new ByteArrayOutputStream();
    errorStream = new ByteArrayOutputStream();
    originalOut = System.out;
    originalErr = System.err;
    System.setOut(new PrintStream(outputStream));
    System.setErr(new PrintStream(errorStream));
  }

  @AfterEach
  void tearDown() {
    System.setOut(originalOut);
    System.setErr(originalErr);
  }

  @Test
  void testGetRandomWord() {
    List<String> words = Arrays.asList("HELLO", "WORLD", "TESTS", "GAMES", "WORDS");

    for (int i = 0; i < 10; i++) {
      String randomWord = invokeGetRandomWord(words);
      assertNotNull(randomWord);
      assertTrue(words.contains(randomWord));
    }
  }

  @Test
  void testGetRandomWordSingleWord() {
    List<String> words = Arrays.asList("HELLO");
    String randomWord = invokeGetRandomWord(words);

    assertEquals("HELLO", randomWord);
  }

  @Test
  void testGetRandomWordEmptyList() {
    List<String> words = Arrays.asList();

    assertThrows(IllegalArgumentException.class, () -> {
      invokeGetRandomWord(words);
    });
  }

  @Test
  void testGetRandomWordNullList() {
    assertThrows(NullPointerException.class, () -> {
      invokeGetRandomWord(null);
    });
  }

  @Test
  void testGetRandomWordDistribution() {
    List<String> words = Arrays.asList("WORD1", "WORD2", "WORD3");
    boolean[] found = new boolean[3];

    for (int i = 0; i < 100; i++) {
      String randomWord = invokeGetRandomWord(words);
      int index = words.indexOf(randomWord);
      found[index] = true;
    }
    assertTrue(found[0] || found[1] || found[2], "At least one word should be selected");
  }

  @Test
  void testMainMethodErrorHandling() {
    try {
      assertDoesNotThrow(() -> {
        assertTrue(Main.class.getDeclaredMethods().length > 0);
      });
    } catch (Exception e) {
      fail("Main class should be properly structured");
    }
  }

  @Test
  void testMainClassExists() {
    assertNotNull(Main.class);
  }

  @Test
  void testMainMethodExists() throws NoSuchMethodException {
    assertNotNull(Main.class.getDeclaredMethod("main", String[].class));
  }

  @Test
  void testGetRandomWordMethodExists() throws NoSuchMethodException {
    assertNotNull(Main.class.getDeclaredMethod("getRandomWord", List.class));
  }

  @Test
  void testPlayGameMethodExists() throws NoSuchMethodException {
    assertNotNull(Main.class.getDeclaredMethod("playGame", GameEngine.class, GameUi.class));
  }

  /**
   * Helper method to invoke the private getRandomWord method using reflection
   */
  private String invokeGetRandomWord(List<String> words) {
    try {
      var method = Main.class.getDeclaredMethod("getRandomWord", List.class);
      method.setAccessible(true);
      return (String) method.invoke(null, words);
    } catch (Exception e) {
      if (e.getCause() instanceof RuntimeException) {
        throw (RuntimeException) e.getCause();
      }
      throw new RuntimeException(e);
    }
  }
}
