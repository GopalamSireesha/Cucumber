package practiceQA;
	import java.util.*;
	public class Main {
		public static void main(String args[]) {
			FlatInfo fi=new FlatInfo();
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the number of flat records :");
			int n=sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the flat records :");
			for(int i=0;i<n;i++) {	
			String m=sc.nextLine();
			String arr[]=m.split(":");
			if(arr.length!=2) {
				System.out.println("Invalid records entered");
				return;
			}
			String flatId=arr[0];
			String blockName=arr[1];
			fi.addFlatDetails(flatId,blockName);
			}
			System.out.println("Enter the BlockName :");
			String name=sc.nextLine();
			List<String> result=fi.getTheFlatNumberByBlockName(name);
			if(result.isEmpty()) {
				System.out.println("The List is empty !");
				return;
			}
			for(String s:result) {
				System.out.println(s);
			}
		}
	}
