package factory_method;

public class SmsNotification extends Notification {

    @Override
    public void send(String text) {
        System.out.printf("[SMS]: %s \n", text );
    }
}
