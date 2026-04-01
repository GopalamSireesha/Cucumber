package practiceQA;

import java.util.ArrayList;
import java.util.List;

public class CoffeeOrder {
	    private ArrayList<String> coffeeOrderList;

	    public CoffeeOrder() {
	        coffeeOrderList = new ArrayList<String>();
	    }

	    public void addCoffeeOrder(String orderDetails) {
	        coffeeOrderList.add(orderDetails);
	    }

	    public List<String> filterCoffeeOrders(String coffeeType, double minCupSize) {
	        ArrayList<String> result = new ArrayList<String>();
	        for (int i = 0; i < coffeeOrderList.size(); i++) {
	            String order = coffeeOrderList.get(i);
	            String[] parts = order.split(":");
	            // Format: OrderID : CoffeeType : CupSize
	            String orderId = parts[0];
	            String type = parts[1];
	            double size = Double.parseDouble(parts[2]);
	            if (type.equals(coffeeType) && size >= minCupSize) {
	                String formatted = orderId + " - " + String.format("%.1f", size) + " oz";
	                result.add(formatted);
	            }
	        }
	        return result;
	    }
	}


