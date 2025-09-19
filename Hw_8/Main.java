import java.util.*;

/**
 * Main class to demonstrate the SocialNetworkGraph class.
 */
public class Main {

    /**
     * The main method is the entry point of the application.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SocialNetworkGraph network = new SocialNetworkGraph();
        Scanner scanner = new Scanner(System.in);

        // Adding some people for demonstration
        network.addPerson("John Doe", 25, Arrays.asList("reading", "hiking", "cooking"));
        network.addPerson("Jane Smith", 22, Arrays.asList("swimming", "cooking"));
        network.addPerson("Alice Johnson", 27, Arrays.asList("hiking", "painting"));
        network.addPerson("Bob Brown", 30, Arrays.asList("reading", "swimming"));
        network.addPerson("Emily Davis", 28, Arrays.asList("running", "swimming"));
        network.addPerson("Frank Wilson", 26, Arrays.asList("reading", "hiking"));

        // Adding friendships for demonstration
        network.addFriendship("John Doe", "Jane Smith");
        network.addFriendship("John Doe", "Alice Johnson");
        network.addFriendship("Jane Smith", "Bob Brown");
        network.addFriendship("Emily Davis", "Frank Wilson");

        // Finding shortest path for demonstration
        network.findShortestPath("John Doe", "Bob Brown");

        // Counting clusters for demonstration
        network.countClusters();
        
        int choice;
        String name1, name2;

        do {
            printMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            switch (choice) {
                case 1:
                    System.out.println("Enter name:");
                    name1 = scanner.nextLine();
                    System.out.println("Enter age:");
                    int age = scanner.nextInt();
                    System.out.println("Enter hobbies (comma-separated):");
                    network.addPerson(name1, age, Arrays.asList(scanner.next().split(",")));
                    break;
                case 2:
                    System.out.println("Enter name:");
                    name1 = scanner.nextLine();
                    network.removePerson(name1);
                    break;
                case 3:
                    System.out.println("Enter first person's name: ");
                    name1 = scanner.nextLine();
                    System.out.println("Enter second person's name: ");
                    name2 = scanner.nextLine();
                    network.addFriendship(name1, name2);
                    break;
                case 4:
                    System.out.println("Enter first person's name: ");
                    name1 = scanner.nextLine();
                    System.out.println("Enter second person's name: ");
                    name2 = scanner.nextLine();
                    network.removeFriendship(name1, name2);
                    break;
                case 5:
                    System.out.println("Enter first person's name: ");
                    name1 = scanner.nextLine();
                    System.out.println("Enter second person's name: ");
                    name2 = scanner.nextLine();
                    network.findShortestPath(name1, name2);
                    break;
                case 6:
                    System.out.println("Enter person's name: ");
                    name1 = scanner.nextLine();
                    System.out.println("Enter maximum number of suggestions: ");
                    int maxSuggestions = scanner.nextInt();
                    network.suggestFriends(name1, maxSuggestions);
                    break;
                case 7:
                    network.countClusters();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } while (true);
        
    }

    /**
     * Method to print the menu
     */
    private static void printMenu() {
        System.out.println("==== Social Network Analysis Menu: ====");
        System.out.println("1. Add a person");
        System.out.println("2. Remove a person");
        System.out.println("3. Add a friendship");
        System.out.println("4. Remove a friendship");
        System.out.println("5. Find the shortest path");
        System.out.println("6. Suggest friends");
        System.out.println("7. Count clusters");
        System.out.println("8. Exit");
    }
}
