package practiceQA;
public class CargoShip extends Ship {
	    private String containerType;
	    private int noOfContainers;
	 
	    public CargoShip() { }
	 
	    public CargoShip(String shipId, String shipName, String country, int capacity,
	                     String containerType, int noOfContainers) {
	        super(shipId, shipName, country, capacity);
	        this.containerType = containerType;
	        this.noOfContainers = noOfContainers;
	    }
	 
	    public String getContainerType() { return containerType; }
	    public void setContainerType(String containerType) { this.containerType = containerType; }
	 
	    public int getNoOfContainers() { return noOfContainers; }
	    public void setNoOfContainers(int noOfContainers) { this.noOfContainers = noOfContainers; }
	 
	    
	    public double calculateCargoHandlingCost() {
	        double ratePerContainer;
	        switch (containerType) {
	            case "Standard":      ratePerContainer = 2000; break;
	            case "Refrigerated":  ratePerContainer = 5000; break;
	            case "Hazardous":     ratePerContainer = 6000; break;
	            default:              return -1;
	        }
	 
	        double total = ratePerContainer * noOfContainers;
	 
	        
	        if ("Hazardous".equals(containerType) && noOfContainers > 100) {
	            total += total * 0.10;
	        }
	        return total;
	    }
	}


