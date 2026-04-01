package mypackage;

public class Count {

	public static void main(String[] args) {
		int num = 45678, count = 0, temp = num;
		while(num != 0) {
			count++;
			num /= 10;
		}
		System.out.println("count of num: "+ temp +" is " +count);

	}

}
