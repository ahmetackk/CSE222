/**
 * The operator class which extends from person class.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */

public class operator extends person{
    private int wage;
    private customer customers[];

    private int customerindex = 0;

    public operator(customer customers_[], int customerindex_, String name, String surname, String address, String phone, int ID, int wage) {
        super(name, surname, address, phone, ID);
        this.wage = wage;
        define_customers(customers_, customerindex_);
    }

    public void print_operator(){
        System.out.println("Name & Surname: " + getname() + " " + getsurname());
        System.out.println("Address: " + getadress());
        System.out.println("Phone: " + getphone());
        System.out.println("ID: " + getID());
        System.out.println("Wage: " + wage);
        System.out.println("-----------------------");
        print_customer();
    }
    
    public void print_customer(){
        if (customerindex == 0) {
            System.out.println("This operator doesn't have any customer");
            System.out.println("-----------------------");
        }
        else
        {
            for (int i=0; i < customerindex; i++)
            {
                System.out.print("Customer #" + (i+1) + " ");
                if (customers[i] instanceof retail_customer)
                {
                    System.out.println("(a retail customer):");
                }
                else if (customers[i] instanceof corporate_customer)
                {
                    System.out.println("(a corporate customer):");
                }
                customers[i].print_customer();
            }
        }
    }

    public void define_customers(customer customers_[], int customerindex_){
        customer[] operator_customers = new customer[100];
        for (int i=0; i < customerindex_; i++)
        {
            if (customers_[i].getoperatorID() == getID())
            {
                operator_customers[customerindex] = customers_[i];
                customerindex++;
            }
        }
        this.customers = operator_customers;
    }
}
