package project;

public class LoggingDecorator extends InputReaderDecorator {
  public LoggingDecorator(InputReader wrappee) {
    super(wrappee);
  }

  @Override
  public String read(String prompt) {
    String s = wrappee.read(prompt);
    System.out.println("[LOG] Usuário digitou: \"" + s + "\"");
    return s;
  }
}
