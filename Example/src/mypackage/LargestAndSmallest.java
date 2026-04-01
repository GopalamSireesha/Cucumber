package mypackage;

public class LargestAndSmallest {

	public static void main(String[] args) {
		int arr[] = {1,4,3,2,6,8,9};
		int largest = arr[0];
		int smallest = arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest = arr[i];
			}
			if(arr[i]<smallest) {
				smallest = arr[i];
			}
		}
		System.out.println("largest number"+largest);
		System.out.println("smallest number"+smallest);

	}

}
