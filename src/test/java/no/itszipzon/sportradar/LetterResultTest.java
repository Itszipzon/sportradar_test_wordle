package no.itszipzon.sportradar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LetterResultTest {

  @Test
  void testCorrectValue() {
    LetterResult result = LetterResult.CORRECT;
    assertNotNull(result);
    assertEquals("CORRECT", result.name());
  }

  @Test
  void testPresentValue() {
    LetterResult result = LetterResult.PRESENT;
    assertNotNull(result);
    assertEquals("PRESENT", result.name());
  }

  @Test
  void testAbsentValue() {
    LetterResult result = LetterResult.ABSENT;
    assertNotNull(result);
    assertEquals("ABSENT", result.name());
  }

  @Test
  void testEnumValues() {
    LetterResult[] values = LetterResult.values();
    assertEquals(3, values.length);

    assertTrue(containsValue(values, LetterResult.CORRECT));
    assertTrue(containsValue(values, LetterResult.PRESENT));
    assertTrue(containsValue(values, LetterResult.ABSENT));
  }

  @Test
  void testValueOf() {
    assertEquals(LetterResult.CORRECT, LetterResult.valueOf("CORRECT"));
    assertEquals(LetterResult.PRESENT, LetterResult.valueOf("PRESENT"));
    assertEquals(LetterResult.ABSENT, LetterResult.valueOf("ABSENT"));
  }

  @Test
  void testValueOfInvalidThrowsException() {
    assertThrows(IllegalArgumentException.class, () -> {
      LetterResult.valueOf("INVALID");
    });
  }

  @Test
  void testValueOfNullThrowsException() {
    assertThrows(NullPointerException.class, () -> {
      LetterResult.valueOf(null);
    });
  }

  @Test
  void testEnumEquality() {
    assertEquals(LetterResult.CORRECT, LetterResult.CORRECT);
    assertNotEquals(LetterResult.CORRECT, LetterResult.PRESENT);
    assertNotEquals(LetterResult.CORRECT, LetterResult.ABSENT);
  }

  @Test
  void testEnumOrdinal() {
    assertEquals(0, LetterResult.CORRECT.ordinal());
    assertEquals(1, LetterResult.PRESENT.ordinal());
    assertEquals(2, LetterResult.ABSENT.ordinal());
  }

  private boolean containsValue(LetterResult[] values, LetterResult target) {
    for (LetterResult value : values) {
      if (value == target) {
        return true;
      }
    }
    return false;
  }
}
