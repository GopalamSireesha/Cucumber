package mypackage;

public class SumOfNum {

	public static void main(String[] args) {
		int n = 1234872654, sum = 0;
		while(n != 0) {
			sum = sum + n % 10;
			n = n/10;
		}
		System.out.println("sum of numbers is: "+ sum);
	}

}
