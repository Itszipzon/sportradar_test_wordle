package no.itszipzon.sportradar;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;

public class WordLoader {

  /**
   * Loads in all the valid words from file.
   *
   * @param resourcePath path to the resources folder.
   * @return A list of all valid words.
   * @throws GameException
   */
  public static List<String> loadWords(String resourcePath) throws GameException {
    try (InputStream inputStream = WordLoader.class.getResourceAsStream(resourcePath)) {
      if (inputStream == null) {
        throw new GameException("Words file not found: " + resourcePath);
      }

      List<String> words = new BufferedReader(new InputStreamReader(inputStream)).lines()
          .map(String::trim).filter(line -> line.length() == GameConstants.WORD_LENGTH)
          .map(String::toUpperCase).collect(Collectors.toList());

      if (words.isEmpty()) {
        throw new GameException("No valid words found in: " + resourcePath);
      }

      return words;
    } catch (IOException e) {
      throw new GameException("Failed to read words file: " + resourcePath, e);
    }
  }
}