import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class RandomInputGenerator {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java RandomInputGenerator <output_file>");
            return;
        }
        RandomInputGenerator randomInputGenerator = new RandomInputGenerator();

        String outputFile = args[0];
        randomInputGenerator.generateRandomInput(outputFile, 1000);
    }

    /** 
     * Generate random input file
     * @param outputFile The output file
     * @param size Number of commands to generate
     */
    public void generateRandomInput(String outputFile, int size) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            Random random = new Random();
            for (int i = 0; i < size; i++) {
                int command = random.nextInt(4);
                switch (command) {
                    case 0:
                        bw.write("ADD " + generateRandomStock());
                        break;
                    case 1:
                        bw.write("REMOVE " + generateRandomSymbol());
                        break;
                    case 2:
                        bw.write("SEARCH " + generateRandomSymbol());
                        break;
                    case 3:
                        bw.write("UPDATE " + generateRandomSymbol() + " " + generateRandomStock());
                        break;
                }
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Generate a random stock
     * @return a random stock
     */
    private String generateRandomStock() {
        return generateRandomSymbol() + " " + generateRandomPrice() + " " + generateRandomVolume() + " " + generateRandomMarketCap();
    }

    /**
     * Generate a random symbol
     * @return a random symbol
     */
    private String generateRandomSymbol() {
        int leftLimit = 65; // letter 'A'
        int rightLimit = 90; // letter 'Z'
        int targetStringLength = 3;

        Random random = new Random();
        StringBuilder buffer = new StringBuilder(targetStringLength);
        for (int i = 0; i < targetStringLength; i++) {
            int randomLimitedInt = leftLimit + (int)(random.nextFloat() * (rightLimit - leftLimit + 1));
            buffer.append((char) randomLimitedInt);
        }
        return buffer.toString();
    }

    /**
     * Generate a random price value
     * @return a random price value
     */
    private double generateRandomPrice() {
        Random random = new Random();
        int randomInt = random.nextInt(99999999);
        if (randomInt == 0) return 0.0;
        if (randomInt < 0) {
            randomInt = Math.abs(randomInt);
        }
        return randomInt / 100.0; 
    }

    /** 
     * Generate a random volume value
     * @return a random volume value
     */
    private long generateRandomVolume() {
        Random random = new Random();
        long randomVolume = random.nextLong() * Long.MAX_VALUE;
        if (randomVolume == Long.MIN_VALUE) {
            randomVolume = 0;
        } else {
            randomVolume = Math.abs(randomVolume);
        }
        return randomVolume;
    }

    /**
     * Generate a random market capitalization value
     * @return a random market capitalization value
     */
    private long generateRandomMarketCap() {
        Random random = new Random();
        long randomMarketCap = random.nextLong() * Long.MAX_VALUE;
        if (randomMarketCap == Long.MIN_VALUE) {
            randomMarketCap = 0;
        } else {
            randomMarketCap = Math.abs(randomMarketCap);
        }
        return randomMarketCap;
    }
}