package practiceQA;
public class PassengerShip extends Ship {
	    private String passengerType;
	    private int noOfPassengers;
	 
	    public PassengerShip() { }
	 
	    public PassengerShip(String shipId, String shipName, String country, int capacity,
	                         String passengerType, int noOfPassengers) {
	        super(shipId, shipName, country, capacity);
	        this.passengerType = passengerType;
	        this.noOfPassengers = noOfPassengers;
	    }
	 
	    public String getPassengerType() { return passengerType; }
	    public void setPassengerType(String passengerType) { this.passengerType = passengerType; }
	 
	    public int getNoOfPassengers() { return noOfPassengers; }
	    public void setNoOfPassengers(int noOfPassengers) { this.noOfPassengers = noOfPassengers; }
	 
	   
	    public double calculatePassengerRevenue() {
	        double farePerPassenger;
	        switch (passengerType) {
	            case "Economy":  farePerPassenger = 5000;  break;
	            case "Business": farePerPassenger = 12000; break;
	            case "Luxury":   farePerPassenger = 25000; break;
	            default:         return -1;
	        }
	 
	        double revenue = farePerPassenger * noOfPassengers;
	 
	        
	        if ("Luxury".equals(passengerType) && noOfPassengers > 200) {
	            revenue += revenue * 0.12;
	        }
	        return revenue;
	    }
	}
	 
