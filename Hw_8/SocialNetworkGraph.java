import java.util.*;

/**
 * Social Network Graph class to represent a social network graph and perform operations on it.
 */
public class SocialNetworkGraph {
    Map<String, Person> people = new HashMap<>();
    Map<Person, List<Person>> friendships = new HashMap<>();

    /**
     * Method to add a person to the network
     * @param name Name of the person
     * @param age Age of the person
     * @param hobbies List of hobbies of the person
     */
    public void addPerson(String name, int age, List<String> hobbies) {
        // Check if a person with the same name already exists
        if (people.containsKey(name)) {
            System.out.println("Person with the same name already exists.");
            return;
        }
        Person person = new Person(name, age, hobbies);
        people.put(name, person);
        friendships.put(person, new ArrayList<>());
        System.out.println("Person added: " + person);
    }

    /**
     * Method to remove a person from the network
     * @param name Name of the person to remove
     */
    public void removePerson(String name) {
        Person person = people.get(name);
        // If the person is not found in the network, print a message and return
        if (person != null) {
            people.remove(name);
            friendships.remove(person);
            for (List<Person> friends : friendships.values()) {
                friends.remove(person);
            }
            System.out.println("Person removed: " + person);
        } else {
            System.out.println("Person not found in the network.");
        }
    }

    /**
     * Method to add a friendship between two people
     * @param name1 Name of the first person
     * @param name2 Name of the second person
     */
    public void addFriendship(String name1, String name2) {
        Person person1 = people.get(name1);
        Person person2 = people.get(name2);
        // If either of the persons is not found in the network, print a message and return
        if (person1 != null && person2 != null) {
            // If the friendship already exists, print a message and return
            if (friendships.get(person1).contains(person2)) {
                System.out.println("Friendship already exists between " + person1.name + " and " + person2.name);
                return;
            }
            friendships.get(person1).add(person2);
            friendships.get(person2).add(person1);
            System.out.println("Friendship added between " + person1.name + " and " + person2.name);
        } else {
            System.out.println("One or both persons not found in the network.");
        }
    }

    /**
     * Method to remove a friendship between two people
     * @param name1 Name of the first person
     * @param name2 Name of the second person
     */
    public void removeFriendship(String name1, String name2) {
        Person person1 = people.get(name1);
        Person person2 = people.get(name2);
        if (person1 != null && person2 != null) {
            friendships.get(person1).remove(person2);
            friendships.get(person2).remove(person1);
            System.out.println("Friendship removed between " + person1.name + " and " + person2.name);
        } else {
            System.out.println("One or both persons not found in the network.");
        }
    }

    /**
     * Method to find the shortest path between two people
     * @param startName Name of the starting person
     * @param endName Name of the ending person
     */
    public void findShortestPath(String startName, String endName) {
        Person start = people.get(startName);
        Person end = people.get(endName);

        // If either of the persons is not found in the network, print a message and return
        if (start == null || end == null) {
            System.out.println("One or both persons not found in the network.");
            return;
        }

        // Using BFS to find the shortest path
        Map<Person, Person> prev = new HashMap<>();
        Queue<Person> queue = new LinkedList<>();
        Set<Person> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Person current = queue.poll();

            // If the end person is reached, print the path and return
            if (current == end) {
                printPath(start, end, prev);
                return;
            }

            // Add neighbors to the queue
            for (Person neighbor : friendships.get(current)) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                    prev.put(neighbor, current);
                }
            }
        }

        System.out.println("No path found between " + startName + " and " + endName);
    }

    /**
     * Method to print the shortest path between two people
     * @param start Start person
     * @param end End person
     * @param prev Map to store the previous person in the path
     */
    private void printPath(Person start, Person end, Map<Person, Person> prev) {
        List<String> path = new ArrayList<>();
        for (Person at = end; at != null; at = prev.get(at)) {
            path.add(at.name);
        }
        Collections.reverse(path);
        System.out.println("Shortest path: " + path);
    }

    /**
     * Method to suggest friends for a person based on common hobbies and mutual friends
     * @param name Name of the person
     * @param suggestionNumber Number of suggestions to make
     */
    public void suggestFriends(String name, int suggestionNumber) {
        Map<Person, List<Number>> scoredMap = new HashMap<>();

        Person suggestPerson = people.get(name);
        int commonHobbies, commonFriends;
        float score;

        // Calculate score for each person
        for (Person person : people.values()) {
            if (person != suggestPerson) {
                score = commonFriends = commonHobbies = 0;
                for (String hobby : suggestPerson.hobbies) {
                    if (person.hobbies.contains(hobby)) {
                        score += 0.5;
                        commonHobbies++;
                    }
                }
                for (Person friend : friendships.get(suggestPerson)) {
                    if (friend == person) {
                        score += 1;
                        commonFriends++;
                    }
                }
                scoredMap.put(person, List.of(score, commonFriends, commonHobbies));
            }            
        }

        // Sort the map based on score
        List<Map.Entry<Person, List<Number>>> sorted = new ArrayList<>(scoredMap.entrySet());
        sorted.sort((a, b) -> {
            float scoreA = a.getValue().get(0).floatValue();
            float scoreB = b.getValue().get(0).floatValue();
            return Float.compare(scoreB, scoreA);
        });

        // Print the suggestions
        System.out.println("Suggestions for " + name + ":\n");
        for (int i = 0; i < suggestionNumber; i++) {
            System.out.println(sorted.get(i).getKey().name + " (Score: " + sorted.get(i).getValue().get(0) + " ," + sorted.get(i).getValue().get(1) + " mutual friends, " + sorted.get(i).getValue().get(2) + " common hobies)");
        }
    }

    /**
     * Method to count the number of clusters in the network
     */
    public void countClusters() {
        Set<Person> visited = new HashSet<>();
        List<List<Person>> cluster = new ArrayList<>();
        int count = 0;

        // Iterate through all people and perform BFS to find clusters
        for (Person person : people.values()) {
            if (!visited.contains(person)) {
                List<Person> clustersubList = new ArrayList<>();
                bfs(person, visited, clustersubList);
                count++;
                cluster.add(clustersubList);
            }
        }

        System.out.println("Number of clusters found: " + count);
        System.out.println();

        // Print the clusters
        for (int i = 0; i < count; i++) {
            System.out.println("Cluster " + (i + 1) + ": ");
            for( Person person : cluster.get(i)) {
                System.out.println(person.name);
            }
            System.out.println();
        }
    }

    /**
     * Method to perform BFS to find clusters
     * @param start Start person
     * @param visited Set to store visited persons
     * @param cluster List to store the cluster
     */
    private void bfs(Person start, Set<Person> visited, List<Person> cluster) {
        Queue<Person> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Person current = queue.poll();
            cluster.add(current);

            for (Person neighbor : friendships.get(current)) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }
}
