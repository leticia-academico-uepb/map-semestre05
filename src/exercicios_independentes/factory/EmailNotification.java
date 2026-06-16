package exercicios_independentes.factory;

public class EmailNotification implements Notification{
    @Override
    public void send(String message) {
        System.out.println("[E-mail]: " + message);
    }
}
