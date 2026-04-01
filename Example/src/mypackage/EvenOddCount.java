package mypackage;

public class EvenOddCount {

	public static void main(String[] args) {
		int n = 23456789, even = 0, odd = 0;
		while(n != 0) {
			int d = n % 10;
			if (d % 2 == 0) {
				even++;
			}
			else {
				odd++;
			}
			n /= 10;
		}
		System.out.println("even number count is : "+ even + "odd number count is "+ odd);

	}

}
