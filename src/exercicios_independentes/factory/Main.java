package exercicios_independentes.factory;

public class Main {
    public static void main(String[] args) {

        // 1. Declaramos a variável usando a ABSTRAÇÃO (Interface ou Classe Abstrata)
        NotificationCreator factory;

        System.out.println("--- Cenário 1: Usuário prefere E-mail ---");
        // 2. Instanciamos a fábrica concreta que queremos usar no momento
        factory = new EmailNotificationCreator();

        // 3. Chamamos o método de negócio.
        // Note que o main NÃO SABE que um objeto EmailNotification está sendo criado por baixo dos panos!
        factory.sendNotification("Olá! Seu relatório mensal está pronto.");


        System.out.println("\n--- Cenário 2: Usuário mudou a preferência para SMS ---");
        // 4. O mesmo objeto 'factory' agora recebe uma fábrica de SMS
        factory = new SMSNotificationCreator();

        // 5. Chamamos exatamente o mesmo método de negócio
        factory.sendNotification("Olá! Seu relatório mensal está pronto.");


        System.out.println("\n--- Cenário 3: Alerta urgente via Push Notification ---");

    }
}
