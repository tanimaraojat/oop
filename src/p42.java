public class p42 {

    void filterProducts(String category) {
        System.out.println("category: " + category);
    }

    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("price range: $" + minPrice + " - $" + maxPrice);
    }

    void filterProducts(String brand, boolean byBrand) {
        System.out.println("brand: " + brand);
    }

    void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("category: " + category);
        System.out.println("Price range: $" + minPrice + " - $" + maxPrice);
    }

    void filterProducts(String category, double minPrice, double maxPrice, String brand) {
        System.out.println("category: " + category);
        System.out.println("Price range: $" + minPrice + " - $" + maxPrice);
        System.out.println("Brand: " + brand);
    }

    public static void main(String[] args) {

        p42 product = new p42();

        product.filterProducts("Electronics");

        product.filterProducts(100, 500);

        product.filterProducts("Apple", true);

        product.filterProducts("Electronics", 100, 500);

        product.filterProducts("Electronics", 100, 500, "Apple");
    }
}


