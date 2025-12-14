import javax.security.auth.login.AppConfigurationEntry;
import java.util.List;

//shows product on the console
class ListService implements AppService{

    @Override
    public void execute (AppConfigurationEntry config) {
        System.out.println("Listing products");

        //repository handles database access
        ProductRepository respository = new ProductRepository();

        // get all products
        List<Product> products = respository.findAll();

        //formatter controls how products are displayed
        ProductFormatter formatter = new ProductFormatter;

        //Loop through all products
        for (Product product : products) {
            System.out.println(formatter.format(product));
        }
    }
}
