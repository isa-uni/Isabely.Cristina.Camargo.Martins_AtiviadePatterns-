package Factory_Method_criacional;

public class EmailNotification implements Notification{
    @Override
    public void send(String message){
        System.out.println("Envio por Email. Mensagem: " + message);
    }
}
