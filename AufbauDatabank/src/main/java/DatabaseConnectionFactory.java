class DatabaseConnectionFactory {

    public void createConnection(AppConfig config){
        System.out.println("Connecting to database: " + config.dbUrl);
    }
}
