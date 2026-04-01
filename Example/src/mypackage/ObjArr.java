package mypackage;

public class ObjArr {

	public static void main(String[] args) {
		Object a[]= {1 ,"siri",1.76,"ammu"};
//		for(Object x:a) {
//			System.out.print(x);
//		}
		for (int i=0; i<=a.length-1; i++) {
			Object x = a[i];
			System.out.println(x);
		}

	}

}
