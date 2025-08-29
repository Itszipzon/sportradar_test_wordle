package no.itszipzon.sportradar;

public class GuessValidator {

  private String message;
  private boolean valid;

  public GuessValidator(String message, boolean valid) {
    this.message = message;
    this.valid = valid;
  }

  public String getMessage() {
    return message;
  }

  public boolean isValid() {
    return valid;
  }

}
