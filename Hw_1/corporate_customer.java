/**
 * The corporate_customer class which extends from customer class.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */


public class corporate_customer extends customer {
    private String company_name;

    public corporate_customer(order orders[], int orderindex, String name, String surname, String address, String phone, int ID, int operator_ID, String company_name) {
        super(orders, orderindex, name, surname, address, phone, ID, operator_ID);
        this.company_name = company_name;
    }

    public void print_customer(){
        System.out.println("Name & Surname: " + getname() + " " + getsurname());
        System.out.println("Address: " + getadress());
        System.out.println("Phone: " + getphone());
        System.out.println("ID: " + getID());
        System.out.println("Operator ID: " + getoperatorID());
        System.out.println("Company Name: " + company_name);        
        super.print_orders();
        System.out.println("-----------------------");
    }

    
}
