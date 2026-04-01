package mypackage;

public class EvenOddArr {

	public static void main(String[] args) {
	int arr[] = {1,2,3,4,5,6,7,8,9};
	int even_count = 0; int odd_count = 0;
	for(int x:arr) {
		if (x%2==0) {
			even_count++;}
		else if(x%2 != 0) {
			odd_count++;}
	}
	System.out.println("count of even numbers in arr: "+even_count);
	System.out.println(odd_count);
	}

}
