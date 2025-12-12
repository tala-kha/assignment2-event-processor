package database;

public class ConnectionPool {
    private static ConnectionPool instance;
    private ConnectionPool() {}
    public static ConnectionPool getInstance(){
        if(instance == null) instance = new ConnectionPool();
        return instance;
    }
    public void execute(String query){ System.out.println("[CONNECTION] executed: " + query); }
}
