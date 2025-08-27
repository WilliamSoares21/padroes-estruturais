package project;

public class SimpleNotification extends Notification {
  public SimpleNotification(MessageSender sender) {
    super(sender);
  }

  @Override
  public void sendMessage(String body) {
    sender.send(body);
  }
}
