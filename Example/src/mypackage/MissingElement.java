package mypackage;

public class MissingElement {

	public static void main(String[] args) {
		int a1[] = {1,4,3,5};
		int n = 5;
		int sum1 = 0;
		for(int i=0; i <a1.length; i++)
			sum1 += a1[i];
		
		int sum2 = n * (n+1) /2;
		int res = sum2 - sum1;
		System.out.println("the missing element is: " +res);
				
	}

}
