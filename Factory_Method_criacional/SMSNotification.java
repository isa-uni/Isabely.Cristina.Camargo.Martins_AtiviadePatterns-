package Factory_Method_criacional;

public class SMSNotification implements Notification{
    @Override
    public void send(String message){
        System.out.println("Envio por SMS. Mensagem: " + message);
    }
}
