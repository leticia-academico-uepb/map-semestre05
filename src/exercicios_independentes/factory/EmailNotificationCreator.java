package exercicios_independentes.factory;

public class EmailNotificationCreator extends NotificationCreator{
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
