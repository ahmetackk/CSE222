import java.util.*;

/**
 * Class to represent a person with a name, age, hobbies and timestamp
 */
public class Person {
    String name;
    int age;
    List<String> hobbies;
    Date timestamp;

    /**
     * Constructor to create a new person
     * @param name Name of the person
     * @param age Age of the person
     * @param hobbies List of hobbies of the person
     */
    public Person(String name, int age, List<String> hobbies) {
        this.name = name;
        this.age = age;
        this.hobbies = new ArrayList<>(hobbies);
        this.timestamp = new Date();
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Hobbies: " + hobbies + ")";
    }
}
