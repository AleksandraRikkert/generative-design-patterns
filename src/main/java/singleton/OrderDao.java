package singleton;

public class OrderDao {

    private ConnectionPool connectionPool = ConnectionPool.getConnectionPool();

    public void doWork() {
        System.out.println("Используется экземпляр Pool ");
        connectionPool.getConnection();
    }
}
