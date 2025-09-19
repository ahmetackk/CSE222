/**
 * The order class.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */

public class order {
    private String product_name;
    private int count;
    private int total_price;
    private int status;
    private int customer_ID;

    public void print_order(){
        System.out.print("Product name: " + product_name + " - Count: " + count + " - Total Price: " + total_price);

        switch (status)
        {
            case 0:
                System.out.println(" - Status: Initialized.");
                break;
            case 1:
                System.out.println(" - Status: Processing.");
                break;
            case 2:
                System.out.println(" - Status: Completed.");
                break;
            case 3:
                System.out.println(" - Status: Cancelled.");
                break;
            default:
                break;
        }
            
    }

    public order(String product_name, int count, int total_price, int status, int customer_ID){
        this.product_name = product_name;
        this.count = count;
        this.total_price = total_price;
        this.status = status;
        this.customer_ID = customer_ID;
    }

    public int getcustomer_ID() {
        return customer_ID;
    }
}
