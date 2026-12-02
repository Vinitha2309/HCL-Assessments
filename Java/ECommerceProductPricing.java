import java.util.Scanner;

class Product {
    protected int productId;
    protected String productName;
    protected double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public double calculateDiscount() {
        return 0.0;
    }

    public double calculateFinalPrice() {
        return price - calculateDiscount();
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }
}

class ElectronicsProduct extends Product {
    public ElectronicsProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 12.0 / 100.0;
    }
}

class ClothingProduct extends Product {
    public ClothingProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 20.0 / 100.0;
    }
}

class GroceryProduct extends Product {
    public GroceryProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 5.0 / 100.0;
    }
}

public class ECommerceProductPricing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int productType = sc.nextInt();
        int productId = sc.nextInt();
        String productName = sc.next();
        double price = sc.nextDouble();
        Product product;

        if (productType == 1) {
            product = new ElectronicsProduct(productId, productName, price);
        } else if (productType == 2) {
            product = new ClothingProduct(productId, productName, price);
        } else {
            product = new GroceryProduct(productId, productName, price);
        }

        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Product Name: " + product.getProductName());
        System.out.printf("Discount: %.2f%n", product.calculateDiscount());
        System.out.printf("Final Price: %.2f%n", product.calculateFinalPrice());
        sc.close();
    }
}
