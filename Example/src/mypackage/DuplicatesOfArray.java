package mypackage;

import java.util.Scanner;

public class DuplicatesOfArray {

	public static void main(String[] args) {
		int arr[] = {10,20,20,30,10,40,40};
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number: ");
		int n = sc.nextInt();
		int count = 0; 
		for(int x:arr) {
			if (x == n) {
				count++;
			}
		}
        System.out.println(count);
	}

}
