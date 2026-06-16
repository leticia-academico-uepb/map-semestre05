package exercicios_independentes.factory;

public abstract class NotificationCreator {
    protected abstract Notification createNotification();

    public void sendNotification(String message){
        Notification notification = createNotification();
        notification.send(message);
    }

    // --- NOVO MÉTODO DE NEGÓCIO 2: Agendar envio ---
    public void scheduleNotification(String message, String dateTime) {
        // Veja o reaproveitamento: ele também usa o factory method!
        Notification notification = createNotification();
        System.out.println("[Agendamento] Mensagem programada para " + dateTime);
        notification.send(message);
    }

    // --- NOVO MÉTODO DE NEGÓCIO 3: Registro de Log ---
    public void sendWithLog(String message) {
        System.out.println("[LOG] Iniciando processo de auditoria...");

        Notification notification = createNotification();
        notification.send(message);

        System.out.println("[LOG] Mensagem enviada com sucesso para o banco de dados.");
    }
}
