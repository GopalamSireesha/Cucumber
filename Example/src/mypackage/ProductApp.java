package mypackage;

import java.util.Scanner;

class Product {
    private int productId;
    private String productType;
    private int noOfProduct;
    private double perProductPrice;

    public Product(int productId, String productType, int noOfProduct, double perProductPrice) {
        this.productId = productId;
        this.productType = productType;
        this.noOfProduct = noOfProduct;
        this.perProductPrice = perProductPrice;
    }

    public int getProductId() { return productId; }
    public String getProductType() { return productType; }
    public int getNoOfProduct() { return noOfProduct; }
    public double getPerProductPrice() { return perProductPrice; }
}

class DomesticProduct extends Product {
    private double discount;
    public DomesticProduct(int productId, String productType, int noOfProduct,
                           double perProductPrice, double discount) {
        super(productId, productType, noOfProduct, perProductPrice);
        this.discount = discount;
    }

    public double calculateDomesticProductPrice() {
        double total = getPerProductPrice() * getNoOfProduct();
        return total - (total * discount / 100);
    }
}

class ImportedProduct extends Product {
    private double additionalTax;

    public ImportedProduct(int productId, String productType, int noOfProduct,
                           double perProductPrice, double additionalTax) {
        super(productId, productType, noOfProduct, perProductPrice);
        this.additionalTax = additionalTax;
    }

    public double calculateImportedProductPrice() {
        double total = getPerProductPrice() * getNoOfProduct();
        return total + additionalTax;
    }
}

public class ProductApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product id");
        int id = Integer.parseInt(sc.nextLine());

        System.out.println("Enter product type");
        String type = sc.nextLine();

        if (!type.equals("DomesticProduct") && !type.equals("ImportedProduct")) {
            System.out.println(type + " is an invalid product type");
            sc.close();
            return;
        }

        System.out.println("Enter number of products");
        int qty = Integer.parseInt(sc.nextLine());

        System.out.println("Enter per product price");
        double price = Double.parseDouble(sc.nextLine());

        if (type.equals("DomesticProduct")) {
            System.out.println("Enter discount percentage");
            double discount = Double.parseDouble(sc.nextLine());

            DomesticProduct dp = new DomesticProduct(id, type, qty, price, discount);
            System.out.println("Total Domestic product price = " + dp.calculateDomesticProductPrice());
        } else {
            System.out.println("Enter additional tax");
            double tax = Double.parseDouble(sc.nextLine());

            ImportedProduct ip = new ImportedProduct(id, type, qty, price, tax);
            System.out.println("Total Imported product price = " + ip.calculateImportedProductPrice());
        }

        sc.close();
    }
}