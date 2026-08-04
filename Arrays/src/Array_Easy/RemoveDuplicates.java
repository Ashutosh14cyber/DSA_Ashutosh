package Array_Easy;
import java.util.*;
//Two Pointer Technique
/*Precondition: The array must be sorted first (otherwise duplicates won’t be adjacent).

Use two pointers:

i → slow pointer (tracks position of unique elements).

j → fast pointer (scans through the array).

Whenever arr[j] != arr[i], increment i and copy arr[j] to arr[i].

At the end, the first i+1 elements are unique.*/
public class RemoveDuplicates {
	public static int removeDuplicates(int[] arr) {
		if (arr.length ==0) return 0;
		int i=0;
		for	(int j=1; j<arr.length;j++) {
			 if (arr[j] != arr[i]) {
	                i++;
	                arr[i] = arr[j];
	            }
	        }
	        return i + 1; // length of unique array
	    }
		

	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements (sorted): ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            
        int len = removeDuplicates(arr);
            System.out.println("Array after removing duplicates: ");
            for (int i1 = 0; i1 < len; i1++) {
                System.out.print(arr[i1] + " ");
        }
	}
	}}


//Another Method Using Hash Set

/*import java.util.*;

public class RemoveDuplicates {
    public static int[] removeDuplicates(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num); // HashSet ensures uniqueness
        }
        // Convert Set back to array
        int[] result = new int[set.size()];
        int i = 0;
        for (int num : set) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};
        int[] uniqueArr = removeDuplicates(arr);
        System.out.println(Arrays.toString(uniqueArr));
    }
}
*/