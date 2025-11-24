package store.model.stock;

public class Stock {
    private final int quantity;
    private final String productName;

    public Stock(int quantity, String productName) {
        this.quantity = quantity;
        this.productName = productName;
    }
}
