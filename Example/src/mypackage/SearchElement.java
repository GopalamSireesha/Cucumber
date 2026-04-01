package mypackage;

import java.util.Scanner;

public class SearchElement {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4};
		Scanner sc = new Scanner(System.in);
		System.out.print("enter number: ");
		int n = sc.nextInt();
		boolean status = false;
		for (int i=0; i <= n; i++){
			if(n == arr[i]) {
				System.out.println("element found");
				status = true;
				break;
			}
			
		}
        if(status == false) {
        	System.out.println("element not found");
        }
	}

}
