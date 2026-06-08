package Factory_Method_criacional;

public class PushNotification implements Notification{
    @Override
    public void send(String message){
        System.out.println("Envio por Push. Mensagem: " + message);
    }
}
