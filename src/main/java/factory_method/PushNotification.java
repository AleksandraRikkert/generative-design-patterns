package factory_method;

public class PushNotification extends Notification {

    @Override
    public void send(String text) {
        System.out.printf("[PUSH]: %s \n", text);
    }
}
