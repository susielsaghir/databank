class AppConfig {
    //Configuration values
    String dbUrl;
    String dbUser;
    String dbPassword;
    String mode;
    boolean onlyActive;
    double minimumPrice;

    //constructor = method that creates the object
    public AppConfig (String dbUrl, String dbUser, String dbPassword,
                      String mode, boolean onlyActive, double minimumPrice) {
        this.dbUrl = dbUrl;
        this.dbUser = dbUser;
        this.dbPassword = dbPassword;
        this.mode= mode;
        this.onlyActive= onlyActive;
        this.minimumPrice=minimumPrice;
    }

}
