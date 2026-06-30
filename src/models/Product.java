package models;

public class Product extends BaseEntity {
    private String name;
    private double price;
    private int quantity;

    // Constructor
    public Product(String id, String name, double price, int quantity) {
        super(id); // Gọi lên BaseEntity để thiết lập ID và CreatedAt
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters và Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Ghi đè phương thức toString để in thông tin ra Console dễ nhìn hơn
    @Override
    public String toString() {
        return String.format("ID: %s | Tên: %-15s | Giá: %10.2f | SL: %d",
                getId(), name, price, quantity);
    }
}