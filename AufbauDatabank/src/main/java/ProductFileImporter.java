import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//reads products from a file (JSON simulated)
class ProductFileImporter {
    public List<Product> readProducts(Path file) throws IOException{
        System.out.println("Reading products from file: " + file);

        //simulated read from JSON
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Klettergurt Basic", 49.99, true));
        products.add(new Product(2, "Sicherungsgerät Pro", 89.50, false));
        return products;
    }
}
