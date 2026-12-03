package ecommerce;
import java.util.Scanner;
import java.math.BigDecimal;
import java.util.Random;


public class App {

    public static void main( String[] args ) {
        try (Scanner scan = new Scanner(System.in)) {
            Product[] inventory = generateData(1000000);
            OrderedSearch search = new OrderedSearch(inventory);
            ProductCatalog catalog = new ProductCatalog(inventory);
            final int min = 1;
            final int maxUserProducts = 50; //Maximum number of products to display for ratings and price searches
            String prompt;
            
            System.out.println("Welcome to EZ Shopping, the best place to find any product by any metric that your heart desires! We have a wide variety of products, and we can help you find the best ones based on your preferences.");
            
            String sentinel = "y";
            
            while (sentinel.equalsIgnoreCase("y")){
                System.out.println("We have " + inventory.length + " products in our inventory. How would you like to search for products?");
                System.out.println("""
                                               To search products by ratings, enter "r".
                                               To search products by price, enter "p".
                                               To search products by id, enter "i".""");
                
                String searchChoice = scan.nextLine().trim();
                System.out.println();
                
                switch (searchChoice.toLowerCase().trim()) { //normalize input for switch choice
                    case "r":
                        System.out.println("""
                                                               You have chosen to search products by ratings.
                                                               To search for the worst-rated products, enter "w".
                                                               To search for the best-rated products, enter "b".""");
                        String ratingChoice = scan.nextLine().trim();
                        System.out.println();
                        
                        //Input validation for ratingChoice
                        while(!ratingChoice.equalsIgnoreCase("w") && !ratingChoice.equalsIgnoreCase("b")) {
                            System.out.println("Invalid choice. Please enter \"w\" or \"b\".");
                            ratingChoice = scan.nextLine().trim();
                            System.out.println();
                        }
                        
                        if (ratingChoice.equalsIgnoreCase("w")){
                            prompt = "You have chosen to search for the worst-rated products. How many would you like to see? (Please enter a number between 1 and " + maxUserProducts + ").";
                            System.out.println(prompt);
                            int numProducts = getValidInt(scan, min, maxUserProducts); 
                            System.out.println();
                            
                            //Using a maxHeap for the worst-rated products; record time-taken to produce the results
                            RatingsHeap heap = new RatingsHeap(numProducts, inventory);
                            

                            long startTime = System.nanoTime();
                            heap.maxHeap();
                            long endTime = System.nanoTime();
                            long duration = endTime - startTime;
                            double milliseconds = duration / 1_000_000.0; //Convert nanoseconds to milliseconds
                            System.out.println("Time taken to find the worst-rated products: " + milliseconds + " milliseconds");
                            heap.print();
                        }

                        else if (ratingChoice.equalsIgnoreCase("b")){
                            prompt = "You have chosen to search for the best-rated products. How many would you like to see? (Please enter a number between 1 and " + maxUserProducts + ").";
                            System.out.println(prompt);
                            int numProducts = getValidInt(scan, min, maxUserProducts); 
                            System.out.println();
                            
                            //Using a minHeap for the best-rated products; record time-taken to produce the results
                            RatingsHeap heap = new RatingsHeap(numProducts, inventory);

                            long startTime = System.nanoTime();
                            heap.minHeap();
                            long endTime = System.nanoTime();
                            long duration = endTime - startTime;
                            double milliseconds = duration / 1_000_000.0; //Convert nanoseconds to milliseconds
                            System.out.println("Time taken to find the best-rated products: " + milliseconds + " milliseconds");
                            heap.print();
                        }
                        break;
                        
                    case "p":
                        //Brenden's code for searching by price
                        System.out.println("""
                                                                You have chosen to search for products by price
                                                                To search by price, enter "p".
                                                                To search for the lowest-priced products, enter "l".
                                                                To search for the highest-priced products, enter "h".
                                                                To search for products in a price range, enter "r" """);
                        String priceChoice = scan.nextLine().trim();
                        System.out.println();
                        
                        while(!priceChoice.equalsIgnoreCase("p") && !priceChoice.equalsIgnoreCase("l") && !priceChoice.equalsIgnoreCase("h") && !priceChoice.equalsIgnoreCase("r")) {
                                System.out.println("Invalid choice. Please enter \"p\", \"l\", \"h\", or \"r\".");
                                priceChoice = scan.nextLine().trim();
                                System.out.println();
                            }
                        
                        if (priceChoice.equalsIgnoreCase("p")) {
                            prompt = "You have chosen to search for products by price. Please enter the price of the item(s) you are looking for.";
                            System.out.println(prompt);
                            BigDecimal price = getValidBigDecimal(scan);
                            System.out.println();
                            
                            System.out.println(search.findByPrice(price));
                        }
                        
                        if (priceChoice.equalsIgnoreCase("l")){
                            prompt = "You have chosen to search for the lowest-priced products. How many would you like to see? (Please enter a number between 1 and " + maxUserProducts + ").";
                            System.out.println(prompt);
                            int numProducts = getValidInt(scan, min, maxUserProducts);
                            System.out.println();
         
                            search.printAllAscending(numProducts);
                        }
                        
                        if (priceChoice.equalsIgnoreCase("h")){
                            prompt = "You have chosen to search for the highest-priced products. How many would you like to see? (Please enter a number between 1 and " + maxUserProducts + ").";
                            System.out.println(prompt);
                            int numProducts = getValidInt(scan, min, maxUserProducts); 
                            System.out.println();

                            search.printAllDescending(numProducts);
                        }
                        
                        if (priceChoice.equalsIgnoreCase("r")){   
                            prompt = "You have chosen to search for products by price range.";
                            System.out.println(prompt);
                            
                            System.out.println("Please enter the minimum price: ");
                            BigDecimal minimum = getValidBigDecimal(scan);
                            
                            System.out.println("Please enter the maximum price: ");
                            BigDecimal maximum = getValidBigDecimal(scan);
                            System.out.println();
                            
                            //Correction if user enters maximum before minimum
                            if (minimum.compareTo(maximum) > 0) {
                                BigDecimal temp = minimum;
                                minimum = maximum;
                                maximum = temp;
                            }
                            
                            System.out.println(search.getPricesInRange(minimum,maximum));
                        }
                        break;

                    case "i":
                        //Code for searching by name/ID
                        prompt = "You have chosen to search for products by ID Please enter the ID of the item you are looking for.";
                            System.out.println(prompt);
                            String id = scan.nextLine();
                            System.out.println();
                            String result = catalog.findById(id);
                            if (result != null) {
                                System.out.println(result);
                            } else {
                                System.out.println("Product not found or invalid ID format: " + id.trim());
                            }
                        break;
                    
                    default:
                        System.out.println("Invalid choice.");
                    break;
                    
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
                
                System.out.println("""
                                   
                                   To search again, enter "y".
                                   To exit, enter "n".""");
                
                sentinel = scan.nextLine().trim();
                System.out.println();
                
                //Validation if users try to enter anything other than accepted sentinel-related values.
                while (!sentinel.equalsIgnoreCase("y") && !sentinel.equalsIgnoreCase("n")) {
                    System.out.println("Invalid choice. Please enter \"y\" to search again or \"n\" to exit.");
                    sentinel = scan.nextLine().trim();
                    System.out.println();
                }
            }
            
            //Reached when sentinel is not "y"
            System.out.println("Thank you for using EZ Shopping! We hope you found what you were looking for.");
            System.out.println("Program terminated.");
        }
    }


    //Generates an array of products with random prices and ratings, and incremental IDs
    public static Product[] generateData(int dataSize){
        Product [] data = new Product[dataSize];
        Random rand = new Random();

        for (int i=0; i<dataSize; i++){
            String id = toId(i);
            BigDecimal price = BigDecimal.valueOf(rand.nextInt(30001), 2);
            BigDecimal rating = BigDecimal.valueOf(rand.nextInt(1001), 2);

            data[i] = new Product(id, price, rating);
        }
        return data;
    }

    //ID format is AAA-00 to ZZZ-99, where the numbers are incremented first and then the letters
    private static String toId(int i) {
        int num = i % 100;
        int letters = i / 100;
        char c = (char) ('A' + letters % 26);
        char b = (char) ('A' + letters / 26 % 26);
        char a = (char) ('A' + letters / 26 / 26 % 26);
        return "" + a + b + c + "-" + String.format("%02d", num);
    }
    
    //Validation for Int input
    private static int getValidInt(Scanner scan, int min, int max) {
        while (true) {
            String input = scan.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid number. Please enter a value between " + min + " and " + max + ".\n");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number between " + min + " and " + max + ".\n");
            }
        }
    }  
    
    //Validation for BigDecimal input
    private static BigDecimal getValidBigDecimal(Scanner scan) {
        while (true) {
            String input = scan.nextLine().trim().replace("$", "");
            try {
                BigDecimal value = new BigDecimal(input);
                if (value.compareTo(BigDecimal.ZERO) >= 0) {
                    return value;
                }
                System.out.println("Invalid price. Please enter a non-negative amount (e.g., 19.99).\n");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number (e.g., 19.99).\n");
            }
        }
    }
}
