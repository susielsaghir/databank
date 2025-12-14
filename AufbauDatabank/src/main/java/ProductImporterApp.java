import javax.security.auth.login.AppConfigurationEntry;
import javax.security.auth.login.Configuration;
import java.util.List;

public class ProductImporterApp {
    //this method is the entry point
    static void main(String[] args) {
        System.out.println("Starting Product Importer");

        //load configuration (settings) like mode, DB credentials etc.
        AppConfigurationEntry config = ConfigurationManager.load(args);

        //this is an interface
        //the variable can point to different implementations
        AppService service;

        //decide what the program should do
        if (config.mode.equalsIgnoreCase("list")) {
            service = new ListService(); //show products
        }else {
            service = new ImportService(); //import products
        }
        //run the selected service
        service.execute(config);

        System.out.println("Program finished");

    }
}
