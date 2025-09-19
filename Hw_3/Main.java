/**
 * The main class which uses the Inventory class to manage an inventory of electronic devices.
 *
 * @author Ahmet Acıkök
 * @since 24.03.2024
 */

import java.util.Scanner;

public class Main {
    /**
     * Main method of the program. Prints the main menu and handles user input.
     * @param args
     */
    public static void main(String[] args) {
        TV tv1 = new TV("Samsung 4K", 7999.99, 10);
        Mouse mouse1 = new Mouse("Logitech G502", 299.99, 20);
        Smartphone smartphone1 = new Smartphone("iPhone 12", 9999.99, 5);
        Smartwatch smartwatch1 = new Smartwatch("Apple Watch Series 6", 4999.99, 15);
        Monitor monitor1 = new Monitor("Dell 27-inch", 1999.99, 10);

        Inventory inventory = new Inventory();
        inventory.addDevice(tv1);
        inventory.addDevice(mouse1);
        inventory.addDevice(smartphone1);
        inventory.addDevice(smartwatch1);   
        inventory.addDevice(monitor1);
        
        Scanner inputscanner = new Scanner(System.in);
        int choice;
        String category, name;
        int quantity;
        double price;

        while (true) {
            printMenu();
            choice  = Integer.parseInt(inputscanner.nextLine());
            
            switch (choice)
            {
                case 1:
                    System.out.println("Enter category name: ");
                    category = inputscanner.nextLine();
                    System.out.println("Enter device name: ");
                    name = inputscanner.nextLine();
                    System.out.println("Enter price: ");
                    price = Double.parseDouble(inputscanner.nextLine());
                    System.out.println("Enter quantity: ");
                    quantity = Integer.parseInt(inputscanner.nextLine());

                    switch (category)
                    {
                        case "TV":
                            TV newTV = new TV(name, price, quantity);
                            inventory.addDevice(newTV);
                            System.out.println(newTV.toString() + " added...");
                            break;
                        case "Mouse":
                            Mouse newMouse = new Mouse(name, price, quantity);
                            inventory.addDevice(newMouse);
                            System.out.println(newMouse.toString() + " added...");
                            break;
                        case "Smartphone":
                            Smartphone newSmartphone = new Smartphone(name, price, quantity);
                            inventory.addDevice(newSmartphone);
                            System.out.println(newSmartphone.toString() + " added...");
                            break;
                        case "Smartwatch":
                            Smartwatch newSmartwatch = new Smartwatch(name, price, quantity);
                            inventory.addDevice(newSmartwatch);
                            System.out.println(newSmartwatch.toString() + " added...");
                            break;
                        case "Monitor":
                            Monitor newMonitor = new Monitor(name, price, quantity);
                            inventory.addDevice(newMonitor);
                            System.out.println(newMonitor.toString() + " added...");
                            break;
                        default:
                            System.out.println("Invalid category. Please try again.");
                            break;
                    }
                    break;
                case 2:
                    System.out.println("Enter the name of the device to delete: ");
                    name = inputscanner.nextLine();
                    inventory.removeDevice(name);
                    break;
                case 3:
                    System.out.println("Enter the name of the device to update: ");
                    name = inputscanner.nextLine();
                    System.out.println("Enter new price (leave blank to keep current price): ");
                    String line = inputscanner.nextLine();
                    if (line.equals("")){
                        price = -1;
                    }
                    else{
                        price = Double.parseDouble(line);
                    }
                    System.out.println("Enter new quantity (leave blank to keep current quantity): ");
                    line = inputscanner.nextLine();
                    if (line.equals("")){
                        quantity = -1;
                    }
                    else{
                        quantity = Integer.parseInt(line);
                    }
                    System.out.println(name + " details updated...");
                    inventory.updateDevice(name, price, quantity);
                    break;
                case 4:
                    inventory.listDevices();
                    break;
                case 5:
                    inventory.findCheapestDevice();
                    break;
                case 6:
                    inventory.sortDevicesByPrice();
                    break;
                case 7:
                    System.out.println("Total inventory value:" + inventory.calculateTotalInventoryValue());
                    break;
                case 8:
                    System.out.println("Enter the name of the device to restock: ");
                    name = inputscanner.nextLine();
                    System.out.println("Do you want to add or remove stock (Add/Remove): ");
                    String action = inputscanner.nextLine();
                    inventory.restockDevice(name, action);
                    break;
                case 9:
                    inventory.exportInventoryReport();
                    break;
                case 0:
                    inputscanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

        }
        
    }

    /**
     * Prints the main menu of the program.
     */
    private static void printMenu() {
        System.out.println("----------------------------------------");
        System.out.println("Welcome to the Electronics Inventory Management System! \n\nPlease select an option: \n1. Add a new device\n2. Remove a device\n3. Update device details\n4. List all devices\n5. Find the cheapest device\n6. Sort devices by price\n7. Calculate total inventory value\n8. Restock a device\n9. Export inventory report\n0. Exit");
        System.out.println("----------------------------------------");
    }
}