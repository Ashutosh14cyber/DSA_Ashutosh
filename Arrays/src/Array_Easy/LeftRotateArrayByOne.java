package Array_Easy;
import java.util.*;
/*Left rotation by one means every element shifts one position to the left.

The first element moves to the end.
We loop from i = 0 to i = arr.length - 2 (index 3 in this case):

first = arr[0] = 1


i = 0 → arr[0] = arr[1] → [2, 2, 3, 4, 5]

i = 1 → arr[1] = arr[2] → [2, 3, 3, 4, 5]

i = 2 → arr[2] = arr[3] → [2, 3, 4, 4, 5]

i = 3 → arr[3] = arr[4] → [2, 3, 4, 5, 5]
arr[arr.length - 1] = first
[2, 3, 4, 5, 1]

*/
public class LeftRotateArrayByOne {
	

	
	    public static void leftRotateByOne(int[] arr) {
	        if (arr.length == 0) return;

	        int first = arr[0]; // store first element
	        for (int i = 0; i < arr.length - 1; i++) {//len -1 coz we r shifting i to i+1
	            arr[i] = arr[i + 1]; // shift left
	        }
	        arr[arr.length - 1] = first; // put first at end
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter size of array: ");
	        int n = sc.nextInt();
	        int[] arr = new int[n];

	        System.out.println("Enter elements: ");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        leftRotateByOne(arr);

	        System.out.println("Array after left rotation by one: ");
	        System.out.println(Arrays.toString(arr));
	    }
	}


