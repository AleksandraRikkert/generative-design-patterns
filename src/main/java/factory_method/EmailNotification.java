package factory_method;

public class EmailNotification extends Notification{

    @Override
    public void send(String text) {
        System.out.printf("[EMAIL]: %s \n",text);
    }
}
