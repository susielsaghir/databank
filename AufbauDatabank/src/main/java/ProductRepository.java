import java.util.ArrayList;
import java.util.List;

class ProductRepository {

    //simulates database access
    //save multiple products
    public void insertAll(List<Product> products) {
        System.out.println("Saving products to database");
        for (Product p : products) {
            System.out.println("saved product: " + p.name);

        }
    }

    //load all products
    public List<Product> findAll(){
        //fake data instead of real database
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Klettergurt Basic", 49.99, true));
        products.add(new Product(2, "Sicherungsgerät Pro", 89.50, false));
        return products;
    }
}
