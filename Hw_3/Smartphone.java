/**
 * Smartphone class that implements Device interface
 *
 * @author Ahmet Acıkök
 * @since 24.03.2024
 */

public class Smartphone implements Device{
    private String category;
    private String name;
    private double price;
    private int quantity;

    public Smartphone(String name, double price, int quantity){
        this.category = "Smartphone";
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String getCategory() {
        return category;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Category: " + category + ", Name: " + name + ", Price: " + price + ", Quantity: " + quantity;
    }
}
