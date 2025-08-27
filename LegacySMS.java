package project;

public class LegacySMS {
  private String phone;

  public LegacySMS(String phone) {
    this.phone = phone;
  }

  public void sendSMS(String number, String text) {
    // Simula envio SMS (legado)
    System.out.println("[LegacySMS] Enviando SMS para " + number + ": " + text);
  }
}
