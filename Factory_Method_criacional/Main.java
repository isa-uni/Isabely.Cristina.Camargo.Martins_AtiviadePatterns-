package Factory_Method_criacional;

public class Main {
    public static void main(String[] args) {

        NotificationService service;

        service = new NotificationService(new EmailNotificationFactory());
        service.sendNotification("Bem-vindo ao sistema!");

        service = new NotificationService(new SMSNotificationFactory());
        service.sendNotification("Claro Ofertas!");

        service = new NotificationService(new PushNotificationFactory());
        service.sendNotification("Você recebeu uma nova mensagem!");
    }
}
