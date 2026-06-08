package Decorator_estrutural;

public class EmailNotifier implements Notifier{
    @Override
    public void send(String message) {
        System.out.println("Enviando EMAIL: " + message);
        
    }
}
