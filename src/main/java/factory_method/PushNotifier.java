package factory_method;

public class PushNotifier extends Notifier {

    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}
