import DependencyInjection.EmailService;
import DependencyInjection.NotificationService;
import DependencyInjection.SmsService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NotificationService emailNotifier=new NotificationService(new EmailService());
        emailNotifier.notify("hello via email");

        NotificationService smsNotifier=new NotificationService(new SmsService());
        smsNotifier.notify("hello via sms");

        emailNotifier.setService(new SmsService());
        emailNotifier.notify("now passing sms instead of email");
    }
}