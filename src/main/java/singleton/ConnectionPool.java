package singleton;

import java.util.UUID;

public class ConnectionPool {

    private UUID id;


    private ConnectionPool() {
        this.id = UUID.randomUUID();
    }

    public void getConnection() {
        System.out.println("conn -" + this.id);
    }

    public static ConnectionPool getConnectionPool(){
        return Holder.INSTANCE;
    }

    private static class Holder {

        private static final ConnectionPool INSTANCE = new ConnectionPool();
    }
}
