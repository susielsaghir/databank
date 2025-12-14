class Product {

    //simple data object (POJO)
    long id;
    String name;
    double price;
    boolean active;

    public Product(long id, String name, double price, boolean active){
        this.id= id;
        this.name=name;
        this.price=price;
        this.active=active;
    }
}
