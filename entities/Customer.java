package entities;

public class Customer {
    private String name;
    private String phone;
    private String category;
    private String productName;
    private String quantity;

    public Customer(String name, String phone, String category, String productName, String quantity) {
        this.name = name;
        this.phone = phone;
        this.category = category;
        this.productName = productName;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCategory() {
        return category;
    }

    public String getProductName() {
        return productName;
    }

    public String getQuantity() {
        return quantity;
    }
}
