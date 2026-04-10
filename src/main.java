import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Initialize empty train consist
        List<String> bogies = new ArrayList<>();

        // Display initial state
        System.out.println("Train consist initialized.");

        // Display bogie count
        System.out.println("Initial number of bogies: " + bogies.size());
        System.out.println("Program is ready...");
    }
}

