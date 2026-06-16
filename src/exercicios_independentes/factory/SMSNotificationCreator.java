package exercicios_independentes.factory;

public class SMSNotificationCreator extends NotificationCreator{
    @Override
    protected Notification createNotification(){
        return new SMSNotification();
    }
}
