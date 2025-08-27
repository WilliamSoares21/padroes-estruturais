package project;

public class LegacySMSAdapter implements MessageSender {
  private LegacySMS legacy;
  private String targetNumber;

  public LegacySMSAdapter(LegacySMS legacy, String targetNumber) {
    this.legacy = legacy;
    this.targetNumber = targetNumber;
  }

  @Override
  public void send(String message) {
    legacy.sendSMS(targetNumber, message);
  }
}
