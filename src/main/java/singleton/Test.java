package singleton;

public class Test {
    public static void main(String[] args) {
        UserDao userDao = new UserDao();
        OrderDao orderDao = new OrderDao();

        userDao.doWork();
        orderDao.doWork();
    }
}
