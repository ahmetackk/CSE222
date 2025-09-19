/**
 * The person class.
 *
 * @author Ahmet Acıkök
 * @since 02.03.2024
 */

public class person {
    private String name;
    private String surname;
    private String address;
    private String phone;   
    private int ID;

    public String getname() { return name;}
    public String getsurname() { return surname;}
    public String getadress() { return address;}
    public String getphone() { return phone;}
    public int getID() { return ID; }

    public person(String name, String surname, String address, String phone, int ID){
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.phone = phone;
        this.ID = ID;
    }

}