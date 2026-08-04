package Array_Easy;
import java.util.*;

public class Finding_Largest_Element {
	public static void Largest_Element() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Size of the Array:");
		int n=sc.nextInt();
		int arr1[]=new int[n];
		System.out.print("Enter the elements of the array:");
		for (int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();
			
		}
		
		int max=arr1[0];
		for (int i=0;i<n;i++) {
			if (arr1[i]> max) {
				max =arr1[i];
			}
		}
		System.out.println("Max element is :"+max);
	}

	public static void main(String[] args) {
		
		Largest_Element();
	}

}
