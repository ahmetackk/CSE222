/**
 * The complete customer tracking program with main function.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */

import java.io.File;
import java.util.Scanner;

public class customertracking {

    private order[] orders = new order[100];
    private customer[] customers = new customer[100];
    private operator[] operators = new operator[100];
    private int orderindex_ = 0;
    private int customerindex_ = 0;
    private int operatorindex_ = 0;

    private String fileString;

    public customertracking(String fileString){
        this.fileString = fileString;
    }

    public static void main(String args[]){
        
        customertracking mycustomertracking = new customertracking("content.txt");
        try
        {
            mycustomertracking.readFile();
            
            System.out.println("Please enter your ID...");
            Scanner inputscanner = new Scanner(System.in);
            int takenID = inputscanner.nextInt();
            
            try
            {
                person myperson = mycustomertracking.findID(takenID);
                
                if (myperson instanceof customer)
                {
                    System.out.println("*** Customer Screen ***");
                    System.out.println("-----------------------");
                    ((customer)myperson).print_customer();
                }
                else if (myperson instanceof operator)
                {
                    System.out.println("*** Operator Screen ***");
                    System.out.println("-----------------------");
                    ((operator)myperson).print_operator();
                }
            }
            catch (Exception e)
            {
                System.out.println("No operator/customer was found with ID " + takenID + ". Please try again.");
            }

            inputscanner.close();
        }
        catch(Exception e)
        {
            // WILL BE IGNORE
        }
        
    }

    public person findID(int takenID) throws Exception {
        for (int i=0; i<customerindex_; i++) {
            if (customers[i].getID() == takenID)
            {
                return customers[i];
            }
        }
        for (int i=0; i<operatorindex_; i++) {
            if (operators[i].getID() == takenID)
            {
                return operators[i];
            }
        }
        throw new Exception("ID is not exist!");
    }

    public void readFile() throws Exception{
        File file = new File(this.fileString);

        try 
        {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                
                readLine(line, orders, customers, operators);
            }
            scanner.close();
        } 
        catch (Exception e) 
        {
            // WILL BE IGNORE
        }
    }

    private void readLine(String line, order[] orders, customer[] customers, operator[] operators) throws Exception{
        String[] items = line.split(";");

        if (!(items.length > 1)){
            throw new Exception("Line doesnt have a semicolon");
        }
        switch (items[0]) 
        {
            case "order":
                readOrder(items);
                break;
            case "retail_customer":
                readRetailCustomer(items);
                break;
            case "corporate_customer":
                readCorporateCustomer(items);
                break;
            case "operator":
                readOperator(items);
                break;
            default:
                throw new Exception("Unknown identifier!");
                
        }
    }

    private void readOrder(String[] items){
        try
        {
            orderErrorHandling(items);

            int count = Integer.parseInt(items[2]);
            int total_price = Integer.parseInt(items[3]);
            int status = Integer.parseInt(items[4]);
            int customer_ID = Integer.parseInt(items[5]);
            
            order neworder = new order(items[1], count, total_price, status, customer_ID);
            orders[orderindex_] = neworder;
            orderindex_++;
        }
        catch (Exception e)
        {
            // WILL BE IGNORE
        }
        
    }

    private void orderErrorHandling(String[] items) throws Exception{

        if (items.length != 6)
        {
            throw new Exception("Missing or extra column for order");
        }

        if (items[1] == " ")
        {
            throw new Exception("Name of order is couldnt read!");
        }

        try 
        {
            int count = Integer.parseInt(items[2]);
            if (count < 0)
            {
                throw new Exception("Integer is negative!");
            }
            if (count == 0)
            {
                throw new Exception("Order has not stock!");
            }
        } 
        catch (NumberFormatException e) 
        {
            throw new Exception("Count of order is couldnt read!");
        }

        try 
        {
            int total_price = Integer.parseInt(items[3]);
            if (total_price < 0)
            {
                throw new Exception("Integer is negative!");
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("Total price of order is couldnt read!");
        }

        try 
        {
            int status = Integer.parseInt(items[4]);
            if (status < 0)
            {
                throw new Exception("Integer is negative!");
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("Status of order is couldnt read!");
        }

        try 
        {
            int customer_ID = Integer.parseInt(items[5]);
            if (customer_ID < 0)
            {
                throw new Exception("Integer is negative!");
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("Customer ID of order is couldnt read!");
        }
    }

    private void readRetailCustomer(String[] items) {
        try
        {
            retail_customerErrorHandling(items);

            int ID = Integer.parseInt(items[5]);
            int operator_ID = Integer.parseInt(items[6]);
                        
            retail_customer new_retail_customer = new retail_customer(orders, orderindex_, items[1], items[2], items[3], items[4], ID, operator_ID);
            customers[customerindex_] = new_retail_customer;
            customerindex_++;
        }
        catch (Exception e)
        {
            // WILL BE IGNORE
        }
        
    }

    private void retail_customerErrorHandling(String[] items) throws Exception{

        if (items.length != 7)
        {
            throw new Exception("Missing or extra column for order");
        }

        if (items[1] == " ")
        {
            throw new Exception("Name of customer is couldnt read!");
        }

        if (items[2] == " ")
        {
            throw new Exception("Surname of customer is couldnt read!");
        }

        if (items[3] == " ")
        {
            throw new Exception("Adress of customer is couldnt read!");
        }

        if (items[4] == " ")
        {
            throw new Exception("Phone of customer is couldnt read!");
        }

        try 
        {
            int ID = Integer.parseInt(items[5]);
            if (ID < 0)
            {
                throw new Exception("Integer is negative!");
            }
            for (int i=0; i < customerindex_; i++)
            {
                if (customers[i].getID() == ID)
                {
                    throw new Exception("This ID is already exist!");
                }
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("ID of customer is couldnt read!");
        }

        try 
        {
            int operator_ID = Integer.parseInt(items[6]);
            if (operator_ID < 0)
            {
                throw new Exception("Integer is negative!");
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("Operator ID of customer is couldnt read!");
        }
    }

    private void readCorporateCustomer(String[] items){
        try
        {
            corporate_customerErrorHandling(items);

            int ID = Integer.parseInt(items[5]);
            int operator_ID = Integer.parseInt(items[6]);
                        
            corporate_customer new_corporate_customer = new corporate_customer(orders, orderindex_, items[1], items[2], items[3], items[4], ID, operator_ID, items[7]);
            customers[customerindex_] = new_corporate_customer;
            customerindex_++;
        }
        catch (Exception e)
        {
            // WILL BE IGNORE
        }
        
    }

    private void corporate_customerErrorHandling(String[] items) throws Exception{

        if (items.length != 8)
        {
            throw new Exception("Missing or extra column for order");
        }

        if (items[1] == " ")
        {
            throw new Exception("Name of customer is couldnt read!");
        }

        if (items[2] == " ")
        {
            throw new Exception("Surname of customer is couldnt read!");
        }

        if (items[3] == " ")
        {
            throw new Exception("Adress of customer is couldnt read!");
        }

        if (items[4] == " ")
        {
            throw new Exception("Phone of customer is couldnt read!");
        }

        try 
        {
            int ID = Integer.parseInt(items[5]);
            if (ID < 0)
            {
                throw new Exception("Integer is negative!");
            }
            for (int i=0; i < customerindex_; i++)
            {
                if (customers[i].getID() == ID)
                {
                    throw new Exception("This ID is already exist!");
                }
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("ID of customer is couldnt read!");
        }

        try 
        {
            int operator_ID = Integer.parseInt(items[6]);
            if (operator_ID < 0)
            {
                throw new Exception("Integer is negative!");
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("Operator ID of customer is couldnt read!");
        }

        if (items[7] == " ")
        {
            throw new Exception("Company name of customer is couldnt read!");
        }
    }

    private void readOperator(String[] items){
        try
        {
            operatorErrorHandling(items);

            int ID = Integer.parseInt(items[5]);
            int wage = Integer.parseInt(items[6]);
                        
            operator new_operator = new operator(customers, customerindex_, items[1], items[2], items[3], items[4], ID, wage);
            operators[operatorindex_] = new_operator;
            operatorindex_++;
        }
        catch (Exception e)
        {
            // WILL BE IGNORE
        }
        
    }

    private void operatorErrorHandling(String[] items) throws Exception{

        if (items.length != 7)
        {
            throw new Exception("Missing or extra column for order");
        }

        if (items[1] == " ")
        {
            throw new Exception("Name of operator is couldnt read!");
        }

        if (items[2] == " ")
        {
            throw new Exception("Surname of operator is couldnt read!");
        }

        if (items[3] == " ")
        {
            throw new Exception("Adress of operator is couldnt read!");
        }

        if (items[4] == " ")
        {
            throw new Exception("Phone of operator is couldnt read!");
        }

        try 
        {
            int ID = Integer.parseInt(items[5]);
            if (ID < 0)
            {
                throw new Exception("Integer is negative!");
            }
            for (int i=0; i < customerindex_; i++)
            {
                if (customers[i].getID() == ID)
                {
                    throw new Exception("This ID is already exist!");
                }
            }
            for (int i=0; i < operatorindex_; i++)
            {
                if (operators[i].getID() == ID)
                {
                    throw new Exception("This ID is already exist!");
                }
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("ID of customer is couldnt read!");
        }

        try 
        {
            int wage = Integer.parseInt(items[6]);
            if (wage < 0)
            {
                throw new Exception("Integer is negative!");
            }
        } 
        catch (NumberFormatException e)
        {
            throw new Exception("Operator ID of customer is couldnt read!");
        }

    }

}
