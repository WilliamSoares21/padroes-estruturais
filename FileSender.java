package project;

import java.io.FileWriter;
import java.io.IOException;

public class FileSender implements MessageSender {
  private String filename = "notifications.txt";

  @Override
  public void send(String message) {
    try (FileWriter fw = new FileWriter(filename, true)) {
      fw.write(message + System.lineSeparator());
      System.out.println("[FileSender] Gravado em " + filename);
    } catch (IOException e) {
      System.err.println("Erro ao escrever arquivo: " + e.getMessage());
    }
  }
}
