/**
 * The Inventory class which contains Device objects.
 *
 * @author Ahmet Acıkök
 * @since 24.03.2024
 */

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Date;

public class Inventory {

    private LinkedList<ArrayList<Device>> inventoryList;

    public Inventory() {
        this.inventoryList = new LinkedList<>();
    }

    /**
     * Adds a device to the inventory. Checks if the device category exists in the inventory.
     * @param device The device to be added to the inventory
     */
    public void addDevice(Device device) {
        boolean isAdded = false;
        for (ArrayList<Device> devices : inventoryList) {
            for (Device d : devices) {
                if (d.getCategory().equals(device.getCategory())) {
                    devices.add(device);
                    isAdded = true;
                    break;
                }
            }
        }
        if (!isAdded) {
            ArrayList<Device> newCategory = new ArrayList<>();
            newCategory.add(device);
            inventoryList.add(newCategory);
        }
    }

    /**
     * Removes a device from the inventory. 
     * @param name The name of the device to be removed
     */
    public void removeDevice(String name) {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }

        boolean isRemoved = false;
        for (ArrayList<Device> devices : inventoryList) {
            for (Device device : devices) {
                if (device.getName().equals(name)) {
                    devices.remove(device);
                    isRemoved = true;
                    break;
                }
            }
        }
        if (!isRemoved) {
            System.out.println("Device not found...");
        }
        else {
            System.out.println(name + " removed...");
        }
    }

    /**
     * Updates price and quantity of a device in the inventory.
     * @param name The name of the device to be updated
     * @param price The new price of the device
     * @param quantity The new quantity of the device
     */
    public void updateDevice(String name, double price, int quantity) {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }

        boolean isUpdated = false;
        for (ArrayList<Device> devices : inventoryList) {
            for (Device device : devices) {
                if (device.getName().equals(name)) {
                    if (price != -1) {
                        device.setPrice(price);
                    }
                    if (quantity != -1) {
                        device.setQuantity(quantity);
                    }
                    isUpdated = true;
                    break;
                }
            }
        }
        if (!isUpdated) {
            System.out.println("Device not found...");
        }
        else {
            System.out.println(name + " updated...");
        }
    }

    /**
     * Lists all devices in the inventory.
     */
    public void listDevices() {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }
        
        System.out.println("Device list:");
        int count = 1;
        for (ArrayList<Device> devices : inventoryList) {
            for (Device device : devices) {
                System.out.print(count++ + ". ");
                System.out.println(device.toString());
            }
        }
    }

    /**
     * Finds and prints the cheapest device in the inventory.
     */
    public void findCheapestDevice() {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }

        double minPrice = Double.MAX_VALUE;
        Device cheapestDevice = null;
        for (ArrayList<Device> devices : inventoryList) {
            for (Device device : devices) {
                if (device.getPrice() < minPrice) {
                    minPrice = device.getPrice();
                    cheapestDevice = device;
                }
            }
        }
        System.out.println("The cheapest device is:");
        System.out.println(cheapestDevice.toString());
    }

    /**
     * Sorts all devices in the inventory by price and prints the sorted list.
     */
    public void sortDevicesByPrice() {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }

        List<Device> allDevices = new ArrayList<>();
        for (ArrayList<Device> devices : inventoryList) {
            allDevices.addAll(devices);
        }
        allDevices.sort(Comparator.comparingDouble(Device::getPrice));

        System.out.println("Sorted device list:");
        int count = 1;
        for (Device device : allDevices) {
            System.out.print(count++ + ". ");
            System.out.println(device.toString());
        }

    }

    /**
     * Calculates the total value of the inventory.
     * @return The total value of the inventory
     */
    public double calculateTotalInventoryValue() {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return 0;
        }

        double totalValue = 0;
        for (ArrayList<Device> devices : inventoryList) {
            for (Device device : devices) {
                totalValue += device.getPrice() * device.getQuantity();
            }
        }
        return totalValue;
    }

    /**
     * Restocks a device in the inventory. Accoring to the action, adds or removes stock.
     * @param name The name of the device to be restocked
     * @param action The action to be taken (Add or Remove)
     */
    public void restockDevice(String name, String action) {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }

        Scanner inputscanner = new Scanner(System.in);
        
        switch (action) {
            case "Add":
                System.out.println("Enter the quantity to add: ");
                int quantityadd = Integer.parseInt(inputscanner.nextLine());;
                updateStock(name, quantityadd);
                break;
            case "Remove":
                System.out.println("Enter the quantity to add: ");
                int quantityremove = Integer.parseInt(inputscanner.nextLine());;
                updateStock(name, -quantityremove);
                break;
            default:
                System.out.println("Invalid action...");
                break;
        }
    }

    /**
     * Updates the stock of a device in the inventory.
     * @param name The name of the device
     * @param quantity The quantity to be added or removed
     */
    public void updateStock(String name, int quantity){
        boolean isUpdated = false;
        for (ArrayList<Device> devices : inventoryList) {
            if (devices.get(0).getName().equals(name)) {
                devices.get(0).setQuantity(devices.get(0).getQuantity() + quantity);
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println("Device not found...");
        }
    }

    /**
     * Exports the inventory report to a text file named "inventory_report.txt".
     */
    public void exportInventoryReport() {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty...");
            return;
        }

        try (PrintWriter writer = new PrintWriter("inventory_report.txt")) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMMM yyyy", Locale.ENGLISH);
            String currentDate = dateFormat.format(new Date());

            writer.println("Electronics Shop Inventory Report");
            writer.println("Generated on: " + currentDate);
            writer.println("-------------------------------------------------------------------------");
            writer.println("| No. | Category       | Name                     | Price    | Quantity |");
            writer.println("-------------------------------------------------------------------------");

            int totalDevices = 0;
            double totalValue = 0.0;

            NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);

            int number = 1;
            for (ArrayList<Device> devices : inventoryList) {
                for (Device device : devices) {
                    writer.printf("| %-4d| %-15s| %-25s| %-9s| %-9d|%n",
                            number++, device.getCategory(), device.getName(), device.getPrice(), device.getQuantity());

                    totalDevices += device.getQuantity();
                    totalValue += device.getPrice() * device.getQuantity();
                }
            }
            writer.println("-------------------------------------------------------------------------");
            writer.println("Summary:");
            writer.println("- Total Number of Devices: " + totalDevices);
            writer.println("- Total Inventory Value: " + currencyFormatter.format(totalValue));
            writer.print("End of Report");
            System.out.println("Inventory report written to inventory_report.txt");
        } catch (FileNotFoundException e) {
            System.err.println("Error writing inventory report: " + e.getMessage());
        }
    }
}
