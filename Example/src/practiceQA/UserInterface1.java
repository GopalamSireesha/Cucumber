package practiceQA;
import java.util.Scanner;

public class UserInterface1 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the ship details");
	        String line = sc.nextLine().trim();
	 
	        if (line.startsWith("CargoShip:")) {
	            
	            String[] p = line.split(":", -1);
	            String shipId = p[1];
	            String shipName = p[2];
	            String country = p[3];
	            int capacity = Integer.parseInt(p[4]);
	            String containerType = p[5];
	            int noOfContainers = Integer.parseInt(p[6]);
	 
	            CargoShip cs = new CargoShip(shipId, shipName, country, capacity, containerType, noOfContainers);
	            double cost = cs.calculateCargoHandlingCost();
	            if (cost == -1) {
	                System.out.println("Invalid container type provided for Cargo Ship " + shipName);
	            } else {
	                System.out.println("Calculated Cargo Handling Cost for Ship " + shipName + " is " + cost);
	            }
	 
	        } else if (line.startsWith("PassengerShip:")) {
	           
	            String[] p = line.split(":", -1);
	            String shipId = p[1];
	            String shipName = p[2];
	            String country = p[3];
	            int capacity = Integer.parseInt(p[4]);
	            String passengerType = p[5];
	            int noOfPassengers = Integer.parseInt(p[6]);
	 
	            PassengerShip ps = new PassengerShip(shipId, shipName, country, capacity, passengerType, noOfPassengers);
	            double revenue = ps.calculatePassengerRevenue();
	            if (revenue == -1) {
	                System.out.println("Invalid passenger type provided for Passenger Ship " + shipName);
	            } else {
	                System.out.println("Calculated Passenger Fare Collection for Ship " + shipName + " is " + revenue);
	            }
	        }
	        sc.close();
	    }
	}


