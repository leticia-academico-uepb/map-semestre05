package exercicios_independentes.factory;

public class PushNotification implements Notification{
    @Override
    public void send(String message) {
        System.out.println("[Push-notification]: " + message);
    }
}
