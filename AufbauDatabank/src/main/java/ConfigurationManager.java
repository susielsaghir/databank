import javax.security.auth.login.AppConfigurationEntry;

class ConfigurationManager {

    //reads program arguments and creates an AppConfig object
    public static AppConfigurationEntry load(String[] args) {

        //if no argument is given, default mode = "import"
        String mode = args.length > 0 ? args [0] : "import";

        //create and return configuration object
        return new AppConfigurationEntry(
                "jdbc:mysql://localhost:3306/products", // database URL
                "root", // database user
                "password", // database password
                mode, // program mode
                true, // onlyActive products
                5.0 // minimum price
        );
    }
}
