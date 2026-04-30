package DependencyInjection;

public class NotificationService {
    private MessageService service;
    //constructor DI
    public NotificationService(MessageService service1){
        this.service=service1;
    }
    //setter DI

    public void setService(MessageService service) {
        this.service = service;
    }
    public void notify(String message){
        service.sendMessage(message);
    }
}
