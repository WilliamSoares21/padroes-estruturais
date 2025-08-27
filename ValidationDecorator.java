package project;

public class ValidationDecorator extends InputReaderDecorator {
  public ValidationDecorator(InputReader wrappee) {
    super(wrappee);
  }

  @Override
  public String read(String prompt) {
    String s;
    do {
      s = wrappee.read(prompt);
      if (s == null || s.trim().isEmpty()) {
        System.out.println("Entrada inválida. Por favor, não deixe em branco.");
      }
    } while (s == null || s.trim().isEmpty());
    return s;
  }
}
