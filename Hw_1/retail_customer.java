/**
 * The retail_customer class which extends from customer class.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */

public class retail_customer extends customer{
    public retail_customer(order orders[], int orderindex, String name, String surname, String address, String phone, int ID, int operator_ID){
        super(orders, orderindex, name, surname, address, phone, ID, operator_ID);
    }
}
