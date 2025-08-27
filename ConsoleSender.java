package project;

public class ConsoleSender implements MessageSender {
  @Override
  public void send(String message) {
    System.out.println("[ConsoleSender] " + message);
  }
}
