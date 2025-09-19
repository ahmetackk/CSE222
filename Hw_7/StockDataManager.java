/**
 * The StockDataManager class manages a collection of stocks using an AVL tree data structure.
 * It provides methods to add or update stocks, remove stocks, search for stocks, update stock details,
 * and print the stock data.
 */
public class StockDataManager {
    private AVLTree avlTree;

    /**
     * Constructs a new StockDataManager object.
     * Initializes the AVL tree.
     */
    public StockDataManager() {
        avlTree = new AVLTree();
    }

    /**
     * Adds or updates a stock with the given symbol, price, volume, and market cap.
     * If a stock with the same symbol already exists, its details are updated.
     * Otherwise, a new stock is created and inserted into the AVL tree.
     *
     * @param symbol    the symbol of the stock
     * @param price     the price of the stock
     * @param volume    the volume of the stock
     * @param marketCap the market cap of the stock
     */
    public void addOrUpdateStock(String symbol, double price, long volume, long marketCap) {
        Stock existingStock = avlTree.search(symbol);
        if (existingStock != null) {
            existingStock.setPrice(price);
            existingStock.setVolume(volume);
            existingStock.setMarketCap(marketCap);
        } else {
            Stock newStock = new Stock(symbol, price, volume, marketCap);
            avlTree.insert(newStock);
        }
    }

    /**
     * Removes a stock with the given symbol from the AVL tree.
     *
     * @param symbol the symbol of the stock to be removed
     */
    public void removeStock(String symbol) {
        avlTree.delete(symbol);
    }

    /**
     * Searches for a stock with the given symbol in the AVL tree.
     *
     * @param symbol the symbol of the stock to be searched
     * @return the stock with the given symbol, or null if not found
     */
    public Stock searchStock(String symbol) {
        return avlTree.search(symbol);
    }

    /**
     * Updates the details of a stock with the given symbol.
     * If the stock is found, its price, volume, and market cap are updated.
     *
     * @param symbol       the symbol of the stock to be updated
     * @param newPrice     the new price of the stock
     * @param newVolume    the new volume of the stock
     * @param newMarketCap the new market cap of the stock
     */
    public void updateStock(String symbol, double newPrice, long newVolume, long newMarketCap) {
        Stock stock = avlTree.search(symbol);
        if (stock != null) {
            stock.setPrice(newPrice);
            stock.setVolume(newVolume);
            stock.setMarketCap(newMarketCap);
        }
    }

    /**
     * Prints the stock data by performing an in-order traversal of the AVL tree.
     */
    public void print() {
        System.out.println("Stock Data:");
        avlTree.inOrderTraversal();
    }

    /**
     * The main method for testing the StockDataManager class.
     * Creates a StockDataManager object, adds or updates stocks, removes a stock,
     * searches for a stock, and prints the stock data.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        StockDataManager manager = new StockDataManager();
        manager.addOrUpdateStock("AAPL", 150.0, 1000000, 2500000000L);
        manager.addOrUpdateStock("GOOGL", 2800.0, 500000, 1500000000L);
        manager.addOrUpdateStock("BAS", 2800.0, 500000, 1500000000L);
        manager.addOrUpdateStock("CAZ", 2800.0, 500000, 1500000000L);
        manager.addOrUpdateStock("AAPL", 155.0, 1100000, 2500000000L);
        manager.print();
        // System.out.println(manager.searchStock("AAPL"));
        manager.removeStock("AAPL");
        System.out.println(manager.searchStock("AAPL"));
        manager.print();
    }
}
