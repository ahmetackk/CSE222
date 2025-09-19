import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Main method to read the input file and perform a simple performance analysis
     * @param args The command line arguments
     */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Main <input_file>");
            return;
        }

        String inputFile = args[0];
        StockDataManager manager = new StockDataManager();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                processCommand(line, manager);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        List<Long> times = new ArrayList<>();

        List<Long> addTimes = new ArrayList<>();
        List<Long> deleteTimes = new ArrayList<>();
        List<Long> searchTimes = new ArrayList<>();
        List<Long> updateTimes = new ArrayList<>();

        List<Integer> xPoints = new ArrayList<>();
        // Perform a simple performance analysis
        for (int i = 1; i <= 10000; i++){
            times = performPerformanceAnalysis(manager, i);
            addTimes.add(times.get(0));
            updateTimes.add(times.get(1));
            searchTimes.add(times.get(2));
            deleteTimes.add(times.get(3));
            xPoints.add(i);
        }

        String plotType = "scatter"; // Change to "scatter" for scatter plot
        GUIVisualization addgraph = new GUIVisualization("ADD", plotType, xPoints, addTimes); // Create a new instance of GUIVisualization
        GUIVisualization updategraph = new GUIVisualization("UPDATE", plotType, xPoints, updateTimes); // Create a new instance of GUIVisualization
        GUIVisualization searchgraph = new GUIVisualization("SEARCH", plotType, xPoints, searchTimes); // Create a new instance of GUIVisualization
        GUIVisualization deletegraph = new GUIVisualization("DELETE", plotType, xPoints, deleteTimes); // Create a new instance of GUIVisualization
        addgraph.setVisible(true); // Make the frame visible
        updategraph.setVisible(true); // Make the frame visible
        searchgraph.setVisible(true); // Make the frame visible
        deletegraph.setVisible(true); // Make the frame visible
        
    }

    /**
     * Process the command from the input file
     * @param line The command line
     * @param manager The StockDataManager object
     */
    private static void processCommand(String line, StockDataManager manager) {
        String[] tokens = line.split(" ");
        String command = tokens[0];

        switch (command) {
            case "ADD":
                manager.addOrUpdateStock(tokens[1], Double.parseDouble(tokens[2]), Long.parseLong(tokens[3]), Long.parseLong(tokens[4]));
                break;
            case "REMOVE":
                manager.removeStock(tokens[1]);
                break;
            case "SEARCH":
                Stock stock = manager.searchStock(tokens[1]);
                if (stock != null) {
                    System.out.println(stock);
                } else {
                    System.out.println("Stock not found: " + tokens[1]);
                }
                break;
            case "UPDATE":
                manager.updateStock(tokens[1], Double.parseDouble(tokens[3]), Long.parseLong(tokens[4]), Long.parseLong(tokens[5]));
                break;
            default:
                System.out.println("Unknown command: " + command);
                break;
        }
    }

    /**
     * Perform a simple performance analysis
     * @param manager The StockDataManager object
     * @param size The number of operations to perform
     * @return A list of times for each operation
     */
    private static List<Long> performPerformanceAnalysis(StockDataManager manager, int size) {
        List<Long> times = new ArrayList<>();
        long startTime, endTime;

        // Measure time for ADD operation
        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            manager.addOrUpdateStock("SYM" + i, Math.random() * 100, (long) (Math.random() * 1000000), (long) (Math.random() * 1000000000));
        }
        endTime = System.nanoTime();
        times.add((endTime - startTime));

        // Measure time for UPDATE operation
        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            manager.addOrUpdateStock("SYM" + i, Math.random() * 100, (long) (Math.random() * 1000000), (long) (Math.random() * 1000000000));
        }
        endTime = System.nanoTime();
        times.add((endTime - startTime));

        // Measure time for SEARCH operation
        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            manager.searchStock("SYM" + i);
        }
        endTime = System.nanoTime();
        times.add((endTime - startTime));
        // Measure time for REMOVE operation
        startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            manager.removeStock("SYM" + i);
        }
        endTime = System.nanoTime();
        times.add((endTime - startTime));

        System.out.println("Average ADD time: " + times.get(0) + " ns");
        System.out.println("Average UPDATE time: " + times.get(1) + " ns");
        System.out.println("Average SEARCH time: " + times.get(2) + " ns");
        System.out.println("Average REMOVE time: " + times.get(3) + " ns");
        return times;
    }
}
