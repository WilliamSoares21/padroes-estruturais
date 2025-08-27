package project;

public class UrgentNotification extends Notification {
  public UrgentNotification(MessageSender sender) {
    super(sender);
  }

  @Override
  public void sendMessage(String body) {
    sender.send("[URGENT] " + body.toUpperCase());
  }
}
