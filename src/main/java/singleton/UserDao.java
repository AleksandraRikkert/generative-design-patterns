package singleton;

public class UserDao {

    private ConnectionPool connectionPool = ConnectionPool.getConnectionPool();

    public void doWork() {
        System.out.println("Используется экземпляр Pool ");
        connectionPool.getConnection();
    }
}
