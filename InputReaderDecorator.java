package project;

public abstract class InputReaderDecorator implements InputReader {
  protected InputReader wrappee;

  public InputReaderDecorator(InputReader wrappee) {
    this.wrappee = wrappee;
  }
}
