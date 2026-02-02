class Product {
    private double price;
    private int stock;

    void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public static void main(String[] args) {
        Product p = new Product();
        p.setPrice(100);
        p.setStock(5);
        System.out.println("Product updated");
    }
}
