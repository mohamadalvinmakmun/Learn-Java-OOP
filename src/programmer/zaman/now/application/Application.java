package programmer.zaman.now.application;

import programmer.zaman.now.data.Product;
import programmer.zaman.now.data.*;

public class Application {
    static void main() {

        Product product = new Product("Mac Book Pro", 30_000_000);
        System.out.println(product.name);
        System.out.println(product.price);

        Data data = new Data();
    }
}
