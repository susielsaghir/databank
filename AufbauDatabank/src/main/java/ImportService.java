import javax.security.auth.login.AppConfigurationEntry;
import java.util.List;
import java.util.Objects;

//imports products from file (simulated JSON)
class ImportService implements AppService {
    @Override
    public void execute (AppConfigurationEntry config){
        System.out.println("importing products");

        ProductFileImporter importer = new ProductFileImporter();
        ProductRepository repository = new ProductRepository();

        try {
            //read products from file
            List<Product> products = importer.readProducts(Path.of("products.json"));

            //save products to database
            repository.insertAll(products);
            System.out.println("import successful");
        } catch (Exception e) {
            //handle errors
            throw new RuntimeException(e);
            System.out.println("Error during import: " + e.getMessage());

        }
    }
}
