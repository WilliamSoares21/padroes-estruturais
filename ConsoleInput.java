package project;

import java.util.Scanner;

public class ConsoleInput implements InputReader {
  private Scanner scanner = new Scanner(System.in);

  @Override
  public String read(String prompt) {
    System.out.print(prompt);
    return scanner.nextLine();
  }
}
