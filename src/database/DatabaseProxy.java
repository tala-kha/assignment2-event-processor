package database;

public class DatabaseProxy {
    private ConnectionPool pool = ConnectionPool.getInstance();
    public void save(String id, String data){
        System.out.println("[DB PROXY] Using pooled connection");
        pool.execute(id + ":" + data);
    }
}

