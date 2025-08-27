package project;

public class TrimDecorator extends InputReaderDecorator {
  public TrimDecorator(InputReader wrappee) {
    super(wrappee);
  }

  @Override
  public String read(String prompt) {
    String s = wrappee.read(prompt);
    return s == null ? null : s.trim();
  }
}
