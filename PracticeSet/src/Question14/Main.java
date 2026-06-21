package Question14;

public class Main {
    public static void main(String[] args) {
        // Instantiate the loader targeting config.txt
        ConfigLoader loader = new ConfigLoader("config.txt");

        // Execute system setup profile
        loader.loadConfiguration();
    }
}