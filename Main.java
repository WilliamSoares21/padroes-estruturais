package project;

public class Main {
  public static void main(String[] args) {
    // Monta cadeia de decorators para a leitura:
    InputReader reader = new ConsoleInput();
    reader = new TrimDecorator(reader);
    reader = new ValidationDecorator(reader);
    reader = new LoggingDecorator(reader);

    while (true) {
      System.out.println("\n=== Sistema de Notificações (Adapter/Bridge/Decorator) ===");
      System.out.println("1) Enviar SimpleNotification");
      System.out.println("2) Enviar UrgentNotification");
      System.out.println("3) Sair");
      String opt = reader.read("Escolha uma opção: ");

      if (opt.equals("3")) {
        System.out.println("Saindo...");
        break;
      } else if (opt.equals("1") || opt.equals("2")) {
        String text = reader.read("Texto da notificação: ");

        System.out.println("Escolha canal de envio: 1=Console, 2=Arquivo, 3=LegacySMS(Adapter)");
        String c = reader.read("Canal: ");
        MessageSender sender;
        if (c.equals("1")) {
          sender = new ConsoleSender();
        } else if (c.equals("2")) {
          sender = new FileSender();
        } else {
          LegacySMS legacy = new LegacySMS("+5511999999999");
          sender = new LegacySMSAdapter(legacy, "+5511888888888"); // número de demonstração
        }

        Notification n;
        if (opt.equals("1"))
          n = new SimpleNotification(sender);
        else
          n = new UrgentNotification(sender);

        n.sendMessage(text);
      } else {
        System.out.println("Opção inválida.");
      }
    }
  }
}
