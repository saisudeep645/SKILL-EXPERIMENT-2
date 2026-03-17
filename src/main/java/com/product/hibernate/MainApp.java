package com.product.hibernate;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT multiple products
        dao.addProduct(new Product("Laptop", "Dell i5", 50000, 10));
        dao.addProduct(new Product("Mobile", "Samsung", 20000, 25));
        dao.addProduct(new Product("Headphones", "Sony", 3000, 50));

        // READ
        Product p = dao.getProduct(1);
        System.out.println("Product: " + p.getName() + " Price: " + p.getPrice());

        // UPDATE
        dao.updateProduct(1, 55000, 8);

        // DELETE
        dao.deleteProduct(3);

        System.out.println("CRUD Operations Done!");
    }
}