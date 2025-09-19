/**
 * The Device interface which defines the methods that a device should have.
 *
 * @author Ahmet Acıkök
 * @since 24.03.2024
 */

public interface Device {
    /**
     * Returns the category of the device.
     * @return The category of the device
     */
    String getCategory();

    /**
     * Returns the name of the device.
     * @return The name of the device
     */
    String getName();

    /**
     * Sets the name of the device.
     * @param name The name of the device
     */
    void setName(String name);

    /**
     * Returns the price of the device.
     * @return The price of the device
     */
    double getPrice();

    /**
     * Sets the price of the device.
     * @param price The price of the device
     */
    void setPrice(double price);

    /**
     * Returns the quantity of the device.
     * @return The quantity of the device
     */
    int getQuantity();

    /**
     * Sets the quantity of the device.
     * @param quantity The quantity of the device
     */
    void setQuantity(int quantity);

    /**
     * Returns a string representation of the device.
     * @return A string representation of the device
     */
    String toString();
}
