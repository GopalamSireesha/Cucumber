package Practice;

class Customer {
    protected int customerId;
    protected String name;
    
    public Customer() {
    	
    }

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public double calculateFinalAmount(double billAmount) {
        return billAmount; // default: no discount
    }

    public void printBill(double billAmount) {
        System.out.println("Customer: " + name + " (" + getClass().getSimpleName() + ")");
        System.out.println("Original Bill: " + billAmount);
        System.out.println("Final Amount: " + calculateFinalAmount(billAmount));
        System.out.println();
    }
}

class RegularCustomer extends Customer {
    

    public RegularCustomer(int customerId, String name) {
		super(customerId, name);

	}

	@Override
    public double calculateFinalAmount(double billAmount) {
        if (billAmount >= 5000) {
            return billAmount * 0.95; // 5% discount
        }
        return billAmount;
    }
}

class PremiumCustomer extends Customer {
    public PremiumCustomer(int customerId, String name) {
        super(customerId, name);
    }

    @Override
    public double calculateFinalAmount(double billAmount) {
        double amount = billAmount * 0.90; // 10% discount always
        if (billAmount >= 10000) {
            amount = amount * 0.95; // extra 5% on discounted amount
        }
        return amount;
    }
}

// ✅ File must be named Main2.java
public class Main2 {
    public static void main(String[] args) {
        Customer c1 = new RegularCustomer(1, "Abhinav");
        Customer c2 = new PremiumCustomer(2, "Amit");

        c1.printBill(6000);
        c2.printBill(12000);
    }
}
