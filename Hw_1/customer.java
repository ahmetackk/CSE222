/**
 * The customer class which extends from person class.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */

public class customer extends person {
    private order orders[];
    private int operator_ID;

    private int orderindex_ = 0;

    public int getoperatorID() { return operator_ID; }

    public customer(order orders[], int orderindex, String name, String surname, String address, String phone, int ID, int operator_ID){
        super(name, surname, address, phone, ID);
        define_orders(orders, orderindex);
        this.operator_ID = operator_ID;
    }

    public void print_customer(){
        System.out.println("Name & Surname: " + getname() + " " + getsurname());
        System.out.println("Address: " + getadress());
        System.out.println("Phone: " + getphone());
        System.out.println("ID: " + getID());
        System.out.println("Operator ID: " + getoperatorID());
        print_orders();
        System.out.println("-----------------------");
    }

    public void print_orders(){
        for (int i=0; i < orderindex_; i++)
        {
            System.out.print("Order #" + (i+1) + " => ");
            orders[i].print_order();
        }
    }

    public void define_orders(order orders[], int orderindex){
        order[] ret_customer_orders = new order[100];
        for (int i=0; i < orderindex; i++)
        {
            if (orders[i].getcustomer_ID() == getID())
            {
                ret_customer_orders[orderindex_] = orders[i];
                orderindex_++;
            }
        }
        this.orders = ret_customer_orders;
    }   
}
