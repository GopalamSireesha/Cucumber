package Practice;

	// Parent class
	abstract class FoodOrder {
	    protected String orderId;
	    protected String restaurantName;
	    protected double baseAmount;
	    protected double deliveryDistanceKm;

	    // Common fees
	    protected static final double PLATFORM_FEE = 20.0;
	    protected static final double PER_KM_FEE = 10.0;

	    public FoodOrder(String orderId, String restaurantName, double baseAmount, double deliveryDistanceKm) {
	        this.orderId = orderId;
	        this.restaurantName = restaurantName;
	        this.baseAmount = baseAmount;
	        this.deliveryDistanceKm = deliveryDistanceKm;
	    }

	    // Common rule: ₹10 per km (can be overridden)
	    public double calculateDeliveryFee() {
	        return deliveryDistanceKm * PER_KM_FEE;
	    }

	    // Default total: base + delivery + platform
	    public double calculateTotal() {
	        return baseAmount + calculateDeliveryFee() + PLATFORM_FEE;
	    }

	    public void printBill() {
	        System.out.println("========== FOOD ORDER BILL ==========");
	        System.out.println("Order ID      : " + orderId);
	        System.out.println("Restaurant    : " + restaurantName);
	        System.out.println("Order Type    : " + getClass().getSimpleName());
	        System.out.printf ("Base Amount   : ₹%.2f%n", baseAmount);
	        System.out.printf ("Distance (km) : %.2f%n", deliveryDistanceKm);
	        System.out.printf ("Delivery Fee  : ₹%.2f%n", calculateDeliveryFee());
	        System.out.printf ("Platform Fee  : ₹%.2f%n", PLATFORM_FEE);
	        System.out.println("-------------------------------------");
	        System.out.printf ("Final Payable : ₹%.2f%n", calculateTotal());
	        System.out.println();
	    }
	}

	// 1) Regular Delivery: 5% discount if baseAmount >= 500
	class RegularDelivery extends FoodOrder {
	    public RegularDelivery(String orderId, String restaurantName, double baseAmount, double deliveryDistanceKm) {
	        super(orderId, restaurantName, baseAmount, deliveryDistanceKm);
	    }

	    @Override
	    public double calculateTotal() {
	        double discount = (baseAmount >= 500) ? (baseAmount * 0.05) : 0.0;
	        return (baseAmount - discount) + calculateDeliveryFee() + PLATFORM_FEE;
	    }
	}

	// 2) Express Delivery: Express charge ₹50, no discount
	class ExpressDelivery extends FoodOrder {
	    private static final double EXPRESS_CHARGE = 50.0;

	    public ExpressDelivery(String orderId, String restaurantName, double baseAmount, double deliveryDistanceKm) {
	        super(orderId, restaurantName, baseAmount, deliveryDistanceKm);
	    }

	    @Override
	    public double calculateTotal() {
	        return baseAmount + calculateDeliveryFee() + PLATFORM_FEE + EXPRESS_CHARGE;
	    }
	}

	// 3) Premium Delivery: Free delivery, 10% discount always, packaging ₹30
	class PremiumDelivery extends FoodOrder {
	    private static final double PACKAGING_CHARGE = 30.0;

	    public PremiumDelivery(String orderId, String restaurantName, double baseAmount, double deliveryDistanceKm) {
	        super(orderId, restaurantName, baseAmount, deliveryDistanceKm);
	    }

	    @Override
	    public double calculateDeliveryFee() {
	        return 0.0; // Free delivery
	    }

	    @Override
	    public double calculateTotal() {
	        double discount = baseAmount * 0.10; // 10% always
	        return (baseAmount - discount) + calculateDeliveryFee() + PLATFORM_FEE + PACKAGING_CHARGE;
	    }
	}

	// ✅ New public class (so file must be FoodOrderApp.java)
	public class FoodOrderApp {
	    public static void main(String[] args) {
	        FoodOrder[] orders = {
	            new RegularDelivery("OD101", "Burger Hub", 650, 3),
	            new ExpressDelivery("OD102", "Pizza Point", 400, 5),
	            new PremiumDelivery("OD103", "Sushi Corner", 1200, 8)
	        };

	        for (FoodOrder order : orders) {
	            order.printBill(); // Polymorphism
	        }
	    }
	}

