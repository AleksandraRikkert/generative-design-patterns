package factory_method;

public class EmailNotifier extends Notifier {

    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}
