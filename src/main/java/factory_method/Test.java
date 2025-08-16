package factory_method;

public class Test {
    public static void main(String[] args) {

        Notification notification = null;
        Notifier notifier = null;

        switch (args[0]) {
            case "SMS":
                notifier = new SmsNotifier();
                notifier.createNotification().send("Отправлено сообщение");
                break;
            case "EMAIL":
                notifier = new EmailNotifier();
                notifier.createNotification().send("Отправлено сообщение");
                break;
            case "PUSH":
                notifier = new PushNotifier();
                notifier.createNotification().send("Отправлено сообщение");
                break;
            default:
                System.out.println("Такого канала отправки сообщений нет!");

        }
    }
}
