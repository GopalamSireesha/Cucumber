package practiceQA;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface2 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        CoffeeOrder service = new CoffeeOrder();
	        System.out.println("Enter the number of coffee orders to add:");
	        int n = Integer.parseInt(sc.nextLine().trim());
	        System.out.println();
	        System.out.println("Enter the coffee order details (Format: OrderID:CoffeeType:CupSize):");
	        for (int i = 0; i < n; i++) {
	            String line = sc.nextLine().trim();
	            if (line.length() == 0) {
	                i--; // ignore empty line
	                continue;
	            }
	            service.addCoffeeOrder(line);
	        }
	        System.out.println();
	        System.out.println("Enter the coffee type to filter:");
	        String coffeeType = sc.nextLine().trim();
	        System.out.println();
	        System.out.println("Enter the minimum cup size (oz) to filter:");
	        double minCupSize = Double.parseDouble(sc.nextLine().trim());
	        List<String> filtered = service.filterCoffeeOrders(coffeeType, minCupSize);
	        System.out.println();
	        if (filtered.isEmpty()) {
	            System.out.println("No coffee orders found matching the criteria.");
	        } else {
	            System.out.println("Orders with " + coffeeType +
	                               " and cup size greater than or equal to " +
	                               String.format("%.1f", minCupSize) + " oz:");
	            for (String s : filtered) {
	                System.out.println(s);
	            }
	        }
	    }
	}


